package fesa.alan.tareamenudominos3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends Activity {
    public static final String EXTRA_CATEGORY = "extra_category";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        connectCategory(R.id.cardPizzas, R.id.buttonPizzas, ProductData.CATEGORY_PIZZAS);
        connectCategory(R.id.cardPollo, R.id.buttonPollo, ProductData.CATEGORY_POLLO);
        connectCategory(R.id.cardAdicionales, R.id.buttonAdicionales, ProductData.CATEGORY_ADICIONALES);
        connectCategory(R.id.cardBebidas, R.id.buttonBebidas, ProductData.CATEGORY_BEBIDAS);
        findViewById(R.id.buttonRegistro).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        findViewById(R.id.buttonInicioSesion).setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));
    }

    private void connectCategory(int cardId, int buttonId, String category) {
        findViewById(cardId).setOnClickListener(v -> openCategory(category));
        findViewById(buttonId).setOnClickListener(v -> openCategory(category));
    }

    private void openCategory(String category) {
        Intent intent = new Intent(this, CategoryActivity.class);
        intent.putExtra(EXTRA_CATEGORY, category);
        startActivity(intent);
    }
}
