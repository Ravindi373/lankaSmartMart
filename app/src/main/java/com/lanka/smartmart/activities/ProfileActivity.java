package com.lanka.smartmart.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.utils.SessionManager;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileName, tvProfileEmail;
    private ImageView ivProfilePicture, ivEditProfile;
    private CardView cvPersonalInfo, cvMyOrders, cvAddresses,
            cvNotifications, cvHelp, cvAbout;
    private Button btnLogout;
    private BottomNavigationView bottomNavigation;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new SessionManager(this);

        // Find views
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        ivProfilePicture = findViewById(R.id.ivProfilePicture);
        ivEditProfile = findViewById(R.id.ivEditProfile);
        cvPersonalInfo = findViewById(R.id.cvPersonalInfo);
        cvMyOrders = findViewById(R.id.cvMyOrders);
        cvAddresses = findViewById(R.id.cvAddresses);
        cvNotifications = findViewById(R.id.cvNotifications);
        cvHelp = findViewById(R.id.cvHelp);
        cvAbout = findViewById(R.id.cvAbout);
        btnLogout = findViewById(R.id.btnLogout);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Load user info
        loadUserInfo();

        // Edit profile click
        ivEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Edit profile feature coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // Personal Information click
        cvPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Personal information screen coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // My Orders click
        cvMyOrders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "My orders screen coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // Addresses click
        cvAddresses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Delivery addresses screen coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // Notifications click
        cvNotifications.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Notifications settings coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // Help click
        cvHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this,
                        "Help & support coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // About click
        cvAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAboutDialog();
            }
        });

        // Logout button click
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutDialog();
            }
        });

        // Bottom navigation
        bottomNavigation.setSelectedItemId(R.id.nav_profile);
        setupBottomNavigation();
    }

    private void loadUserInfo() {
        if (sessionManager.isLoggedIn()) {
            tvProfileName.setText(sessionManager.getUsername());
            tvProfileEmail.setText(sessionManager.getUserEmail());
        }
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        performLogout();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void performLogout() {
        sessionManager.logoutUser();
        Toast.makeText(this, "Logged out successfully!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About Lanka Smart Mart")
                .setMessage("Version: 1.0.0\n\n" +
                        "Lanka Smart Mart - Your trusted online grocery store.\n\n" +
                        "Groceries delivery in 15 minutes.\n\n" +
                        "© 2026 Lanka Smart Mart. All rights reserved.")
                .setPositiveButton("OK", null)
                .show();
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(
                new BottomNavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                        int itemId = item.getItemId();

                        if (itemId == R.id.nav_home) {
                            startActivity(new Intent(ProfileActivity.this, HomeActivity.class));
                            finish();
                            return true;
                        } else if (itemId == R.id.nav_orders) {
                            Toast.makeText(ProfileActivity.this,
                                    "Orders screen coming soon!", Toast.LENGTH_SHORT).show();
                            return true;
                        } else if (itemId == R.id.nav_cart) {
                            startActivity(new Intent(ProfileActivity.this, CartActivity.class));
                            return true;
                        } else if (itemId == R.id.nav_profile) {
                            return true;
                        }

                        return false;
                    }
                });
    }

    @Override
    protected void onResume() {
        super.onResume();
        bottomNavigation.setSelectedItemId(R.id.nav_profile);
    }
}