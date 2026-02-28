package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.lanka.smartmart.R;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LoginActivity";

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvSignup;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Log.d(TAG, "onCreate started");

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        // Check if already logged in
        if (sessionManager.isLoggedIn()) {
            navigateToHome();
            return;
        }

        // Find views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignup = findViewById(R.id.tvSignup);

        Log.d(TAG, "Views initialized");

        // Login button
        btnLogin.setOnClickListener(v -> loginUser());

        // Signup link
        tvSignup.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, SignupActivity.class));
        });

        Log.d(TAG, "onCreate completed");
    }

    private void loginUser() {
        Log.d(TAG, "loginUser started");

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        Log.d(TAG, "Email: " + email);

        // Validate
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
            return;
        }

        Log.d(TAG, "Validation passed");

        // Check credentials - CORRECTED METHOD CALL
        boolean isValid = databaseHelper.checkUserCredentials(email, password);

        Log.d(TAG, "Credentials valid: " + isValid);

        if (isValid) {
            String username = databaseHelper.getUsername(email);

            Log.d(TAG, "Login successful for user: " + username);

            sessionManager.createLoginSession(email, username);
            Toast.makeText(this, "Login successful! Welcome " + username, Toast.LENGTH_SHORT).show();

            Log.d(TAG, "Navigating to Home");
            navigateToHome();
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToHome() {
        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
        Log.d(TAG, "LoginActivity destroyed");
    }
}