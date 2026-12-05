package com.example.call_and_link;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * ImplicitActivity: Demonstrates how Implicit Intents work in Android.
 * UI - Logic Connection:
 *   - Button (buttonCall): Launches dialer app via Intent.ACTION_DIAL with tel: URI.
 *   - Button (buttonLink): Launches web browser via Intent.ACTION_VIEW with https:// URI.
 */
public class ImplicitActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_implicit);

        // 1. Find UI buttons from layout
        Button buttonCall = findViewById(R.id.buttonCall);
        Button buttonLink = findViewById(R.id.buttonLink);

        // 2. Click listener for Call Button -> Open Phone Dialer
        buttonCall.setOnClickListener(view -> {
            // Implicit Intent specifying the action to dial a number
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:9874561230"));
            startActivity(callIntent);
        });

        // 3. Click listener for Link Button -> Open Web Browser
        buttonLink.setOnClickListener(view -> {
            // Implicit Intent specifying the action to view a URL in browser
            Intent linkIntent = new Intent(Intent.ACTION_VIEW);
            linkIntent.setData(Uri.parse("https://www.google.com"));
            startActivity(linkIntent);
        });
    }
}
