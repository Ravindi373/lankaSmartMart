package com.lanka.smartmart.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import com.lanka.smartmart.R;
import com.lanka.smartmart.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "SplashActivity";
    private static final int SPLASH_DURATION = 3000; // 3 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Log.d(TAG, "SplashActivity started");

        // Initialize SessionManager
        SessionManager sessionManager = new SessionManager(this);

        // Delay for 3 seconds, then navigate
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Check if user is logged in
                if (sessionManager.isLoggedIn()) {
                    Log.d(TAG, "User is logged in, navigating to Home");
                    // User is logged in, go to Home
                    Intent intent = new Intent(SplashActivity.this, HomeActivity.class);
                    startActivity(intent);
                } else {
                    Log.d(TAG, "User not logged in, navigating to Login");
                    // User not logged in, go to Login
                    Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                    startActivity(intent);
                }

                // Close splash activity
                finish();
            }
        }, SPLASH_DURATION);
    }
}