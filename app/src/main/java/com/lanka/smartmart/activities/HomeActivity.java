package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.lanka.smartmart.R;
import com.lanka.smartmart.utils.SessionManager;

public class HomeActivity extends AppCompatActivity {

    private static final String TAG = "HomeActivity";

    // UI Elements
    private CardView cvHouseHold, cvGroceries, cvPersonalCare, cvStationeries;
    private BottomNavigationView bottomNavigation;

    // Session Manager
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(TAG, "HomeActivity onCreate started");

        try {
            setContentView(R.layout.activity_home);
            Log.d(TAG, "setContentView completed successfully");

            sessionManager = new SessionManager(this);

            // Check if user is logged in
            if (!sessionManager.isLoggedIn()) {
                Log.d(TAG, "User not logged in, redirecting to LoginActivity");
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return;
            }

            Log.d(TAG, "User is logged in: " + sessionManager.getUserEmail());

            // Initialize views
            initializeViews();

            // Setup click listeners
            setupClickListeners();

            // Setup bottom navigation
            setupBottomNavigation();

            Log.d(TAG, "HomeActivity onCreate completed successfully");

        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate: " + e.getMessage());
            e.printStackTrace();
            Toast.makeText(this, "Error loading home screen: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }

    private void initializeViews() {
        Log.d(TAG, "Initializing views");

        try {
            // Find CardViews
            cvHouseHold = findViewById(R.id.cvHouseHold);
            cvGroceries = findViewById(R.id.cvGroceries);
            cvPersonalCare = findViewById(R.id.cvPersonalCare);
            cvStationeries = findViewById(R.id.cvStationeries);

            // Find BottomNavigationView
            bottomNavigation = findViewById(R.id.bottomNavigation);

            Log.d(TAG, "Views initialized successfully");

        } catch (Exception e) {
            Log.e(TAG, "Error initializing views: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void setupClickListeners() {
        Log.d(TAG, "Setting up click listeners");

        // HouseHold category
        if (cvHouseHold != null) {
            cvHouseHold.setOnClickListener(v -> {
                Log.d(TAG, "HouseHold clicked");
                Intent intent = new Intent(HomeActivity.this, HouseHoldActivity.class);
                startActivity(intent);
            });
        }

        // Groceries category
        if (cvGroceries != null) {
            cvGroceries.setOnClickListener(v -> {
                Log.d(TAG, "Groceries clicked");
                Intent intent = new Intent(HomeActivity.this, GroceriesActivity.class);
                startActivity(intent);
            });
        }

        // Personal Care category
        if (cvPersonalCare != null) {
            cvPersonalCare.setOnClickListener(v -> {
                Log.d(TAG, "PersonalCare clicked");
                Intent intent = new Intent(HomeActivity.this, PersonalCareActivity.class);
                startActivity(intent);
            });
        }

        // Stationeries category
        if (cvStationeries != null) {
            cvStationeries.setOnClickListener(v -> {
                Log.d(TAG, "Stationeries clicked");
                Intent intent = new Intent(HomeActivity.this, StationeriesActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupBottomNavigation() {
        Log.d(TAG, "Setting up bottom navigation");

        if (bottomNavigation != null) {
            // Set home as selected
            bottomNavigation.setSelectedItemId(R.id.nav_home);

            // Set navigation item selected listener
            bottomNavigation.setOnNavigationItemSelectedListener(
                    new BottomNavigationView.OnNavigationItemSelectedListener() {
                        @Override
                        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                            int itemId = item.getItemId();

                            if (itemId == R.id.nav_home) {
                                return true;
                            } else if (itemId == R.id.nav_orders) {
                                Toast.makeText(HomeActivity.this,
                                        "Orders - Coming soon!", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.nav_cart) {
                                Toast.makeText(HomeActivity.this,
                                        "Cart - Coming soon!", Toast.LENGTH_SHORT).show();
                                return true;
                            } else if (itemId == R.id.nav_profile) {
                                Toast.makeText(HomeActivity.this,
                                        "Profile - Coming soon!", Toast.LENGTH_SHORT).show();
                                return true;
                            }

                            return false;
                        }
                    }
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (bottomNavigation != null) {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
        }
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }
}
