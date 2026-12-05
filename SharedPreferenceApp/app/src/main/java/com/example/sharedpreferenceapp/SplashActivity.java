package com.example.sharedpreferenceapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/* ================================================================================== */
/*                       THIS IS THE SPLASH SCREEN CODE                               */
/* ================================================================================== */
/*
 * SplashActivity: Application Launcher Activity.
 * Functionality:
 *   1. Displays the Splash Screen UI layout (activity_splash.xml) with a smooth entrance animation.
 *   2. Uses Handler postDelayed to wait for 3000ms (3 seconds).
 *   3. Reads SharedPreferences ("IMCAD") to check if "IS_LOGIN" is set to true.
 *   4. Routing logic:
 *        - If IS_LOGIN == true  -> Directs user to HomeActivity.
 *        - If IS_LOGIN == false -> Directs user to LoginActivity.
 *   5. Calls finish() so user cannot return to Splash Screen when pressing Back button.
 * ==================================================================================
 */
@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        setContentView(R.layout.activity_splash);

        // 1. [SPLASH UI ANIMATION] Fade and scale in the splash logo content
        View splashContent = findViewById(R.id.splashContent);
        if (splashContent != null) {
            splashContent.setAlpha(0f);
            splashContent.setScaleX(0.8f);
            splashContent.setScaleY(0.8f);

            splashContent.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(800)
                    .start();
        }

        // 2. [SPLASH LOGIC] Access SharedPreferences named "IMCAD"
        SharedPreferences sharedPreferences = getSharedPreferences("IMCAD", MODE_PRIVATE);

        // 3. [SPLASH DELAY] Handler delays execution for 3000 milliseconds (3 seconds)
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Check if user is already logged in
                boolean isLoggedIn = sharedPreferences.getBoolean("IS_LOGIN", false);

                if (isLoggedIn) {
                    // User already logged in -> Go directly to HomeActivity
                    startActivity(new Intent(SplashActivity.this, HomeActivity.class));
                } else {
                    // User not logged in -> Go to LoginActivity
                    startActivity(new Intent(SplashActivity.this, LoginActivity.class));
                }
                // Close SplashActivity so it won't stay in backstack
                finish();
            }
        }, 3000); // 3000ms delay for Splash Screen
    }
}
