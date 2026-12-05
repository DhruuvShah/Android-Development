package com.example.cameraapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity: Main Entry Screen for Camera App.
 * UI - Logic Connection:
 *   - Button (btnOpen): Opens CameraActivity screen when clicked.
 */
public class MainActivity extends AppCompatActivity {

    private Button btnOpen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. Connect Java object to UI Button via XML ID
        btnOpen = findViewById(R.id.btnOpen);

        // 2. Set click listener to navigate to CameraActivity
        btnOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CameraActivity.class);
                startActivity(intent);
            }
        });
    }
}
