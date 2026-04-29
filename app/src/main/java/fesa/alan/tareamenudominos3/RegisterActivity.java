package fesa.alan.tareamenudominos3;

import android.app.Activity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

public class RegisterActivity extends Activity {
    private EditText editNombre;
    private EditText editApellidos;
    private EditText editCorreo;
    private EditText editContrasenia;
    private Button buttonRegistrar;
    private ProgressBar progressBar;
    private final PizzaApiService apiService = new PizzaApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editNombre = findViewById(R.id.editNombre);
        editApellidos = findViewById(R.id.editApellidos);
        editCorreo = findViewById(R.id.editCorreo);
        editContrasenia = findViewById(R.id.editContrasenia);
        buttonRegistrar = findViewById(R.id.buttonRegistrar);
        progressBar = findViewById(R.id.registerProgress);

        buttonRegistrar.setOnClickListener(v -> register());
    }

    private void register() {
        String nombre = editNombre.getText().toString().trim();
        String apellidos = editApellidos.getText().toString().trim();
        String correo = editCorreo.getText().toString().trim();
        String contrasenia = editContrasenia.getText().toString().trim();

        if (!isValidName(nombre)) {
            editNombre.setError("Nombre invalido");
            return;
        }
        if (!isValidName(apellidos)) {
            editApellidos.setError("Apellidos invalidos");
            return;
        }
        if (!isValidEmail(correo)) {
            editCorreo.setError("Correo invalido");
            return;
        }
        if (!isValidPassword(contrasenia)) {
            editContrasenia.setError("Contrasena de 4 a 12 caracteres");
            return;
        }

        setFormEnabled(false);
        ClienteRequest request = new ClienteRequest(nombre, apellidos, correo, contrasenia);
        apiService.registerClient(request, new ApiCallback() {
            @Override
            public void onSuccess(String message) {
                setFormEnabled(true);
                Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String message) {
                setFormEnabled(true);
                Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }

    private boolean isValidName(String value) {
        return value.length() >= 2 && value.length() <= 64 && value.matches("[A-Za-zÃÃ‰ÃÃ“ÃšÃ¡Ã©Ã­Ã³ÃºÃ‘Ã± ]+");
    }

    private boolean isValidEmail(String value) {
        return value.length() >= 5 && value.length() <= 64 && Patterns.EMAIL_ADDRESS.matcher(value).matches();
    }

    private boolean isValidPassword(String value) {
        return value.length() >= 4 && value.length() <= 12;
    }

    private void setFormEnabled(boolean enabled) {
        editNombre.setEnabled(enabled);
        editApellidos.setEnabled(enabled);
        editCorreo.setEnabled(enabled);
        editContrasenia.setEnabled(enabled);
        buttonRegistrar.setEnabled(enabled);
        progressBar.setVisibility(enabled ? View.GONE : View.VISIBLE);
    }
}