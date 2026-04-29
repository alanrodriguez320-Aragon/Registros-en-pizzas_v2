package fesa.alan.tareamenudominos3;

import android.app.Activity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

public class LoginActivity extends Activity {
    private EditText editCorreoLogin;
    private EditText editContraseniaLogin;
    private Button buttonLogin;
    private ProgressBar progressBar;
    private final PizzaApiService apiService = new PizzaApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editCorreoLogin = findViewById(R.id.editCorreoLogin);
        editContraseniaLogin = findViewById(R.id.editContraseniaLogin);
        buttonLogin = findViewById(R.id.buttonLogin);
        progressBar = findViewById(R.id.loginProgress);

        buttonLogin.setOnClickListener(v -> login());
    }

    private void login() {
        String correo = editCorreoLogin.getText().toString().trim();
        String contrasenia = editContraseniaLogin.getText().toString().trim();

        if (!isValidEmail(correo)) {
            editCorreoLogin.setError("Correo invalido");
            return;
        }
        if (!isValidPassword(contrasenia)) {
            editContraseniaLogin.setError("Contrasena de 4 a 12 caracteres");
            return;
        }

        setFormEnabled(false);
        apiService.login(correo, contrasenia, new ApiCallback() {
            @Override
            public void onSuccess(String message) {
                setFormEnabled(true);
                Toast.makeText(LoginActivity.this, message, Toast.LENGTH_LONG).show();
            }

            @Override
            public void onError(String message) {
                setFormEnabled(true);
                Toast.makeText(LoginActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }

    private boolean isValidEmail(String value) {
        return value.length() >= 5 && value.length() <= 64 && Patterns.EMAIL_ADDRESS.matcher(value).matches();
    }

    private boolean isValidPassword(String value) {
        return value.length() >= 4 && value.length() <= 12;
    }

    private void setFormEnabled(boolean enabled) {
        editCorreoLogin.setEnabled(enabled);
        editContraseniaLogin.setEnabled(enabled);
        buttonLogin.setEnabled(enabled);
        progressBar.setVisibility(enabled ? View.GONE : View.VISIBLE);
    }
}