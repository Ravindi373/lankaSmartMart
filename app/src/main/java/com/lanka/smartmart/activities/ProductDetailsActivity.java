package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.lanka.smartmart.R;
import com.lanka.smartmart.models.Product;
import com.lanka.smartmart.utils.CartManager;
import com.lanka.smartmart.utils.ProductDataManager;

public class ProductDetailsActivity extends AppCompatActivity {

    private ImageView ivBack, ivCart, ivProductImage, ivDecrease, ivIncrease;
    private TextView tvProductName, tvProductPrice, tvProductUnit,
            tvProductDescription, tvQuantity;
    private Button btnAddToCart;
    private Product product;
    private int quantity = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        // Get product ID from intent
        int productId = getIntent().getIntExtra("PRODUCT_ID", -1);
        product = ProductDataManager.getProductById(productId);

        if (product == null) {
            Toast.makeText(this, "Product not found!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Find views
        ivBack = findViewById(R.id.ivBack);
        ivCart = findViewById(R.id.ivCart);
        ivProductImage = findViewById(R.id.ivProductImage);
        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        tvProductUnit = findViewById(R.id.tvProductUnit);
        tvProductDescription = findViewById(R.id.tvProductDescription);
        ivDecrease = findViewById(R.id.ivDecrease);
        tvQuantity = findViewById(R.id.tvQuantity);
        ivIncrease = findViewById(R.id.ivIncrease);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        // Set product data
        displayProductDetails();

        // Back button
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Cart button
        ivCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ProductDetailsActivity.this, CartActivity.class));
            }
        });

        // Quantity controls
        ivDecrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity > 1) {
                    quantity--;
                    updateQuantityDisplay();
                }
            }
        });
        ivIncrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity < product.getStock()) {
                    quantity++;
                    updateQuantityDisplay();
                } else {
                    Toast.makeText(ProductDetailsActivity.this,
                            "Maximum stock reached!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CartManager.getInstance().addToCart(product, quantity);
                Toast.makeText(ProductDetailsActivity.this,
                        quantity + " item(s) added to cart!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
    private void displayProductDetails() {
        // Since we don't have actual product images as resources, show a placeholder
        ivProductImage.setBackgroundColor(0xFFE0E0E0); // Gray placeholder
        tvProductName.setText(product.getName());
        tvProductPrice.setText(String.format("LKR %.2f", product.getPrice()));
        tvProductUnit.setText("Unit Price: LKR " + String.format("%.2f", product.getPrice()));
        tvProductDescription.setText(product.getDescription());
        updateQuantityDisplay();
    }
    private void updateQuantityDisplay() {
        tvQuantity.setText(String.valueOf(quantity));
    }
}