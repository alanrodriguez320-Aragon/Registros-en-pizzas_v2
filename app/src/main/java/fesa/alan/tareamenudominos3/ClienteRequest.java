package fesa.alan.tareamenudominos3;

import org.json.JSONException;
import org.json.JSONObject;

public class ClienteRequest {
    private final String nombre;
    private final String apellidos;
    private final String correo;
    private final String contrasenia;

    public ClienteRequest(String nombre, String apellidos, String correo, String contrasenia) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.correo = correo;
        this.contrasenia = contrasenia;
    }

    public String toJson() throws JSONException {
        JSONObject json = new JSONObject();
        json.put("nombre", nombre);
        json.put("apellidos", apellidos);
        json.put("correo", correo);
        json.put("contrasenia", contrasenia);
        return json.toString();
    }
}