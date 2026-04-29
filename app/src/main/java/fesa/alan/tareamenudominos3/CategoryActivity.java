package fesa.alan.tareamenudominos3;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryActivity extends Activity {
    private ProgressBar progressBar;
    private ProductAdapter adapter;
    private final PizzaApiService apiService = new PizzaApiService();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String category = getIntent().getStringExtra(MainActivity.EXTRA_CATEGORY);
        if (category == null) {
            category = ProductData.CATEGORY_PIZZAS;
        }

        TextView title = findViewById(R.id.categoryTitle);
        title.setText(category);

        List<ProductItem> products = ProductData.getProductsByCategory(category);
        RecyclerView recyclerView = findViewById(R.id.productsRecycler);
        progressBar = findViewById(R.id.categoryProgress);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(products);
        recyclerView.setAdapter(adapter);
        loadRemoteProducts(category);
    }

    private void loadRemoteProducts(String category) {
        progressBar.setVisibility(View.VISIBLE);
        apiService.getProducts(category, new ProductListCallback() {
            @Override
            public void onSuccess(List<ProductItem> products) {
                progressBar.setVisibility(View.GONE);
                adapter.replaceProducts(products);
                Toast.makeText(CategoryActivity.this, "Productos cargados", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String message) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(CategoryActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }
}