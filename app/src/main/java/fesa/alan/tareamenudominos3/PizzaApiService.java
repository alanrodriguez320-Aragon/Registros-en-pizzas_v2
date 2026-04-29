package fesa.alan.tareamenudominos3;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PizzaApiService {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public void getProducts(String category, ProductListCallback callback) {
        executor.execute(() -> {
            try {
                HttpURLConnection connection = createGetConnection(ApiConfig.productsUrl(category));
                int code = connection.getResponseCode();
                String response = readResponse(connection, code);
                if (code == HttpURLConnection.HTTP_OK) {
                    postProductsSuccess(callback, parseProducts(response, category));
                } else {
                    postProductsError(callback, "No se pudieron cargar productos: " + code);
                }
                connection.disconnect();
            } catch (Exception ex) {
                postProductsError(callback, "Error de conexion: " + ex.getMessage());
            }
        });
    }

    public void registerClient(ClienteRequest request, ApiCallback callback) {
        executor.execute(() -> {
            try {
                HttpURLConnection connection = createPostConnection(ApiConfig.registerUrl());
                writeBody(connection, request.toJson());
                int code = connection.getResponseCode();
                String response = readResponse(connection, code);
                if (code == HttpURLConnection.HTTP_CREATED || code == HttpURLConnection.HTTP_OK) {
                    postSuccess(callback, "Registro correcto");
                } else {
                    postError(callback, "No se pudo registrar: " + code + " " + response);
                }
                connection.disconnect();
            } catch (Exception ex) {
                postError(callback, "Error de conexion: " + ex.getMessage());
            }
        });
    }

    public void login(String correo, String contrasenia, ApiCallback callback) {
        executor.execute(() -> {
            try {
                HttpURLConnection connection = createPostConnection(ApiConfig.loginUrl());
                String auth = correo + ":" + contrasenia;
                String encoded = Base64.encodeToString(auth.getBytes(StandardCharsets.UTF_8), Base64.NO_WRAP);
                connection.setRequestProperty("Authorization", "Basic " + encoded);
                int code = connection.getResponseCode();
                String response = readResponse(connection, code);
                if (code == HttpURLConnection.HTTP_OK) {
                    SessionManager.saveToken(extractToken(response));
                    postSuccess(callback, "Inicio de sesion correcto");
                } else {
                    postError(callback, "No se pudo iniciar sesion: " + code + " " + response);
                }
                connection.disconnect();
            } catch (Exception ex) {
                postError(callback, "Error de conexion: " + ex.getMessage());
            }
        });
    }

    public void createOrder(String orderJson, ApiCallback callback) {
        executor.execute(() -> {
            try {
                HttpURLConnection connection = createPostConnection(ApiConfig.orderUrl());
                if (SessionManager.isLoggedIn()) {
                    connection.setRequestProperty("Authorization", "Bearer " + SessionManager.getToken());
                }
                writeBody(connection, orderJson);
                int code = connection.getResponseCode();
                String response = readResponse(connection, code);
                if (code == HttpURLConnection.HTTP_CREATED || code == HttpURLConnection.HTTP_OK) {
                    postSuccess(callback, "Orden registrada");
                } else {
                    postError(callback, "No se pudo registrar orden: " + code + " " + response);
                }
                connection.disconnect();
            } catch (Exception ex) {
                postError(callback, "Error de conexion: " + ex.getMessage());
            }
        });
    }

    private List<ProductItem> parseProducts(String json, String category) throws Exception {
        List<ProductItem> products = new ArrayList<>();
        JSONArray array = new JSONArray(json);
        int fallbackImage = ProductData.getFallbackImage(category);
        for (int i = 0; i < array.length(); i++) {
            JSONObject item = array.getJSONObject(i);
            int id = item.optInt("id");
            String name = item.optString("nombre");
            String description = item.optString("descripcion");
            String ingredients = item.optString("ingredientes");
            String path = item.optString("ruta");
            double price = item.optDouble("precio", 0);
            products.add(new ProductItem(id, name, description, category, path, ingredients, price, fallbackImage));
        }
        return products;
    }

    private String extractToken(String response) {
        if (response == null) {
            return "";
        }
        String trimmed = response.trim();
        if (trimmed.startsWith("{")) {
            try {
                JSONObject json = new JSONObject(trimmed);
                if (json.has("token")) {
                    return json.optString("token");
                }
                if (json.has("jwt")) {
                    return json.optString("jwt");
                }
                if (json.has("id")) {
                    return json.optString("id");
                }
            } catch (Exception ignored) {
                return trimmed;
            }
        }
        return trimmed.replace("\"", "");
    }

    private HttpURLConnection createGetConnection(String urlText) throws Exception {
        URL url = new URL(urlText);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty("Accept", "application/json");
        connection.setDoInput(true);
        return connection;
    }

    private HttpURLConnection createPostConnection(String urlText) throws Exception {
        URL url = new URL(urlText);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setConnectTimeout(15000);
        connection.setReadTimeout(15000);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setRequestProperty("Accept", "application/json");
        connection.setDoInput(true);
        return connection;
    }

    private void writeBody(HttpURLConnection connection, String body) throws Exception {
        connection.setDoOutput(true);
        OutputStream outputStream = connection.getOutputStream();
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
        writer.write(body);
        writer.flush();
        writer.close();
        outputStream.close();
    }

    private String readResponse(HttpURLConnection connection, int code) throws Exception {
        InputStream stream = code >= 200 && code < 300 ? connection.getInputStream() : connection.getErrorStream();
        if (stream == null) {
            return "";
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
        StringBuilder builder = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }
        reader.close();
        return builder.toString();
    }

    private void postSuccess(ApiCallback callback, String message) {
        mainHandler.post(() -> callback.onSuccess(message));
    }

    private void postError(ApiCallback callback, String message) {
        mainHandler.post(() -> callback.onError(message));
    }

    private void postProductsSuccess(ProductListCallback callback, List<ProductItem> products) {
        mainHandler.post(() -> callback.onSuccess(products));
    }

    private void postProductsError(ProductListCallback callback, String message) {
        mainHandler.post(() -> callback.onError(message));
    }
}