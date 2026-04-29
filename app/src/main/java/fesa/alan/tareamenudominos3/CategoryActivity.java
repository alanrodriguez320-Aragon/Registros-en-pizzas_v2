package fesa.alan.tareamenudominos3;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CategoryActivity extends Activity {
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
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProductAdapter(products));
    }
}
