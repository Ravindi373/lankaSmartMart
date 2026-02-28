package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.lanka.smartmart.R;
import com.lanka.smartmart.database.DatabaseHelper;
import com.lanka.smartmart.utils.SessionManager;

public class SignupActivity extends AppCompatActivity {

    private static final String TAG = "SignupActivity";

    private EditText etUsername, etEmail, etContact, etPassword, etConfirmPassword;
    private Button btnSignup;
    private TextView tvLogin;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        Log.d(TAG, "onCreate started");

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        // Find views
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etContact = findViewById(R.id.etContact);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);

        Log.d(TAG, "Views initialized");

        // Signup button
        btnSignup.setOnClickListener(v -> signupUser());

        // Login link
        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(SignupActivity.this, LoginActivity.class));
            finish();
        });

        Log.d(TAG, "onCreate completed");
    }

    private void signupUser() {
        Log.d(TAG, "signupUser started");

        // Get input values
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String contact = etContact.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        Log.d(TAG, "Username: " + username);
        Log.d(TAG, "Email: " + email);

        // Validate username
        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
            etUsername.requestFocus();
            return;
        }

        if (username.length() < 3) {
            Toast.makeText(this, "Username must be at least 3 characters", Toast.LENGTH_SHORT).show();
            etUsername.requestFocus();
            return;
        }

        // Validate email
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter email", Toast.LENGTH_SHORT).show();
            etEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show();
            etEmail.requestFocus();
            return;
        }

        // Validate contact
        if (TextUtils.isEmpty(contact)) {
            Toast.makeText(this, "Please enter contact number", Toast.LENGTH_SHORT).show();
            etContact.requestFocus();
            return;
        }

        if (contact.length() < 10) {
            Toast.makeText(this, "Contact must be at least 10 digits", Toast.LENGTH_SHORT).show();
            etContact.requestFocus();
            return;
        }

        // Validate password
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
            etPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            etPassword.requestFocus();
            return;
        }

        // Validate confirm password
        if (TextUtils.isEmpty(confirmPassword)) {
            Toast.makeText(this, "Please confirm password", Toast.LENGTH_SHORT).show();
            etConfirmPassword.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            etConfirmPassword.requestFocus();
            return;
        }

        Log.d(TAG, "Validation passed");

        // Check if user already exists
        if (databaseHelper.checkUser(email)) {
            Toast.makeText(this, "User already exists with this email", Toast.LENGTH_SHORT).show();
            etEmail.requestFocus();
            return;
        }

        Log.d(TAG, "User does not exist, inserting into database");

        // Insert user - CORRECTED METHOD CALL
        boolean isInserted = databaseHelper.insertUser(username, email, contact, password);

        Log.d(TAG, "Insert result: " + isInserted);

        if (isInserted) {
            // Create session
            sessionManager.createLoginSession(email, username);

            Toast.makeText(this, "Signup successful! Welcome " + username, Toast.LENGTH_SHORT).show();

            Log.d(TAG, "Navigating to Home");

            // Navigate to Home
            Intent intent = new Intent(SignupActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Signup failed. Please try again", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
        Log.d(TAG, "SignupActivity destroyed");
    }
}