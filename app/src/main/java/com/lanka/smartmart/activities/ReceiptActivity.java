package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.lanka.smartmart.R;

public class ReceiptActivity extends AppCompatActivity {

    private ImageView ivBack;
    private TextView tvItemName, tvQuantity, tvUnitPrice, tvTotalPrice,
            tvOrderNumber, tvDeliveryAddress;
    private Button btnThankYou;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        // Get data from intent
        String orderNumber = getIntent().getStringExtra("ORDER_NUMBER");
        String deliveryAddress = getIntent().getStringExtra("DELIVERY_ADDRESS");
        double totalAmount = getIntent().getDoubleExtra("TOTAL_AMOUNT", 0.0);

        // Find views
        ivBack = findViewById(R.id.ivBack);
        tvItemName = findViewById(R.id.tvItemName);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvUnitPrice = findViewById(R.id.tvUnitPrice);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        tvOrderNumber = findViewById(R.id.tvOrderNumber);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);
        btnThankYou = findViewById(R.id.btnThankYou);

        // Display receipt details
        displayReceiptDetails(orderNumber, deliveryAddress, totalAmount);

        // Back button
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToHome();
            }
        });

        // Thank You button
        btnThankYou.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToHome();
            }
        });
    }

    private void displayReceiptDetails(String orderNumber, String deliveryAddress,
                                       double totalAmount) {
        // For simplicity, showing static data
        // In real app, you would pass actual cart item details
        tvItemName.setText("Dish washing Liquid");
        tvQuantity.setText("1");
        tvUnitPrice.setText("LKR 280.00");
        tvTotalPrice.setText(String.format("LKR %.2f", totalAmount));
        tvOrderNumber.setText(orderNumber);
        tvDeliveryAddress.setText(deliveryAddress);
    }

    private void navigateToHome() {
        Intent intent = new Intent(ReceiptActivity.this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        navigateToHome();
    }
}