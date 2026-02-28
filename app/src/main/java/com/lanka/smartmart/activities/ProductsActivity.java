package com.lanka.smartmart.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.models.Product;
import com.lanka.smartmart.adapters.ProductAdapter;
import java.util.ArrayList;
import java.util.List;

public class ProductsActivity extends AppCompatActivity {

    private static final String TAG = "ProductsActivity";

    private RecyclerView rvProducts;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private DatabaseHelper databaseHelper;
    private Toolbar toolbar;
    private String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_products);

        Log.d(TAG, "ProductsActivity onCreate started");

        // Get category from intent
        category = getIntent().getStringExtra("category");
        if (category == null) {
            category = "All";
        }

        // Initialize database
        databaseHelper = new DatabaseHelper(this);

        // Setup toolbar
        setupToolbar();

        // Initialize RecyclerView
        setupRecyclerView();

        // Load products
        loadProducts();
    }

    private void setupToolbar() {
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle(category);
        }
    }

    private void setupRecyclerView() {
        rvProducts = findViewById(R.id.rvProducts);
        rvProducts.setLayoutManager(new GridLayoutManager(this, 2)); // 2 columns

        productList = new ArrayList<>();
        productAdapter = new ProductAdapter(this, productList);
        rvProducts.setAdapter(productAdapter);
    }

    private void loadProducts() {
        productList.clear();

        Cursor cursor;

        if (category.equals("All")) {
            // Get all products
            cursor = databaseHelper.getAllProducts();
        } else {
            // Get products by category
            cursor = databaseHelper.getProductsByCategory(category);
        }

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("product_id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("product_name"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("product_description"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("product_price"));
                String productCategory = cursor.getString(cursor.getColumnIndexOrThrow("product_category"));
                String image = cursor.getString(cursor.getColumnIndexOrThrow("product_image"));
                int stock = cursor.getInt(cursor.getColumnIndexOrThrow("product_stock"));
                double rating = cursor.getDouble(cursor.getColumnIndexOrThrow("product_rating"));

                Product product = new Product(id, name, description, price, productCategory, image, stock, rating);
                productList.add(product);

            } while (cursor.moveToNext());
            cursor.close();
        }

        productAdapter.notifyDataSetChanged();

        Log.d(TAG, "Loaded " + productList.size() + " products");

        if (productList.isEmpty()) {
            Toast.makeText(this, "No products available in this category", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}