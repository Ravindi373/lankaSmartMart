package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.lanka.smartmart.R;
import com.lanka.smartmart.models.CartItem;
import com.lanka.smartmart.utils.CartManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class PaymentActivity extends AppCompatActivity {

    private ImageView ivBack;
    private TextView tvItemName, tvQuantity, tvUnitPrice, tvTotalPrice;
    private TextInputEditText etCardHolderName, etDeliveryAddress, etContactNumber;
    private CheckBox cbSaveDetails;
    private Button btnPayNow;
    private CartManager cartManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        cartManager = CartManager.getInstance();

        // Check if cart is empty
        if (cartManager.isEmpty()) {
            Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Find views
        ivBack = findViewById(R.id.ivBack);
        tvItemName = findViewById(R.id.tvItemName);
        tvQuantity = findViewById(R.id.tvQuantity);
        tvUnitPrice = findViewById(R.id.tvUnitPrice);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        etCardHolderName = findViewById(R.id.etCardHolderName);
        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);
        etContactNumber = findViewById(R.id.etContactNumber);
        cbSaveDetails = findViewById(R.id.cbSaveDetails);
        btnPayNow = findViewById(R.id.btnPayNow);

        // Display order summary
        displayOrderSummary();

        // Back button
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Pay Now button
        btnPayNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processPayment();
            }
        });
    }

    private void displayOrderSummary() {
        List<CartItem> items = cartManager.getCartItems();

        // For simplicity, showing first item details
        if (!items.isEmpty()) {
            CartItem firstItem = items.get(0);
            tvItemName.setText(firstItem.getProductName());
            tvQuantity.setText(String.valueOf(firstItem.getQuantity()));
            tvUnitPrice.setText(String.format("LKR %.2f", firstItem.getPrice()));
        }

        tvTotalPrice.setText(String.format("LKR %.2f", cartManager.getTotal()));
    }

    private void processPayment() {
        String cardHolderName = etCardHolderName.getText().toString().trim();
        String deliveryAddress = etDeliveryAddress.getText().toString().trim();
        String contactNumber = etContactNumber.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(cardHolderName)) {
            etCardHolderName.setError("Card holder name is required");
            etCardHolderName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(deliveryAddress)) {
            etDeliveryAddress.setError("Delivery address is required");
            etDeliveryAddress.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(contactNumber)) {
            etContactNumber.setError("Contact number is required");
            etContactNumber.requestFocus();
            return;
        }

        // Generate order number
        String orderNumber = generateOrderNumber();

        // Navigate to receipt
        Intent intent = new Intent(PaymentActivity.this, ReceiptActivity.class);
        intent.putExtra("ORDER_NUMBER", orderNumber);
        intent.putExtra("DELIVERY_ADDRESS", deliveryAddress);
        intent.putExtra("CONTACT_NUMBER", contactNumber);
        intent.putExtra("TOTAL_AMOUNT", cartManager.getTotal());
        startActivity(intent);

        // Clear cart after successful payment
        cartManager.clearCart();
        finish();
    }

    private String generateOrderNumber() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        String date = sdf.format(new Date());
        int random = new Random().nextInt(9000) + 1000;
        return "ORD" + date + random;
    }
}