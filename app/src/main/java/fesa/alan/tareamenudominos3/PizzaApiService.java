package fesa.alan.tareamenudominos3;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PizzaApiService {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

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
}