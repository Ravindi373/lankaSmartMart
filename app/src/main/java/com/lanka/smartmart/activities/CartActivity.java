package com.lanka.smartmart.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.adapters.CartAdapter;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.models.CartItem;
import com.lanka.smartmart.utils.SessionManager;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartUpdateListener {

    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private List<CartItem> cartItemList;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private Toolbar toolbar;
    private TextView tvSubtotal, tvDelivery, tvTotal;
    private Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        setupToolbar();
        initializeViews();
        loadCartItems();
    }

    private void setupToolbar() {
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Shopping Cart");
        }
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.recyclerView);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvDelivery = findViewById(R.id.tvDelivery);
        tvTotal = findViewById(R.id.tvTotal);
        btnCheckout = findViewById(R.id.btnCheckout);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartItemList = new ArrayList<>();

        // Pass 'this' as OnCartUpdateListener since CartActivity implements it
        cartAdapter = new CartAdapter(this, cartItemList, this);
        recyclerView.setAdapter(cartAdapter);

        btnCheckout.setOnClickListener(v -> {
            if (cartItemList.isEmpty()) {
                Toast.makeText(this, "Cart is empty", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Checkout - Coming soon!", Toast.LENGTH_SHORT).show();
                // TODO: Navigate to payment/checkout screen
            }
        });
    }

    private void loadCartItems() {
        cartItemList.clear();
        String userEmail = sessionManager.getUserEmail();

        Cursor cursor = databaseHelper.getCartItems(userEmail);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int cartId = cursor.getInt(cursor.getColumnIndexOrThrow("cart_id"));
                int productId = cursor.getInt(cursor.getColumnIndexOrThrow("product_id"));
                String productName = cursor.getString(cursor.getColumnIndexOrThrow("product_name"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("product_price"));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));
                String image = cursor.getString(cursor.getColumnIndexOrThrow("product_image"));

                CartItem item = new CartItem(cartId, productId, productName, price, quantity, image);
                cartItemList.add(item);

            } while (cursor.moveToNext());
            cursor.close();
        }

        cartAdapter.notifyDataSetChanged();
        updateTotals();

        if (cartItemList.isEmpty()) {
            Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateTotals() {
        double subtotal = 0;
        for (CartItem item : cartItemList) {
            subtotal += item.getItemTotal();
        }

        double delivery = 0.00; // Free delivery for now
        double total = subtotal + delivery;

        tvSubtotal.setText("Rs. " + String.format("%.2f", subtotal));
        tvDelivery.setText("Rs. " + String.format("%.2f", delivery));
        tvTotal.setText("Rs. " + String.format("%.2f", total));
    }

    // Implementation of OnCartUpdateListener interface
    @Override
    public void onCartUpdated() {
        updateTotals();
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