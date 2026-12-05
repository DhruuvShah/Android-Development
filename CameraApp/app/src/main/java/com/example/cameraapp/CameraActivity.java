package com.example.cameraapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * CameraActivity: Handles launching system Camera intent and displaying captured photo.
 * UI - Logic Connection:
 *   - Button (btnClick): Launches MediaStore.ACTION_IMAGE_CAPTURE camera intent.
 *   - ImageView (img): Displays the Bitmap returned in onActivityResult callback.
 */
public class CameraActivity extends AppCompatActivity {

    private ImageView img;
    private Button btnClick;
    private static final int CAMERA_REQ_CODE = 1000;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_camera);

        // 1. Connect Java views to XML elements
        img = findViewById(R.id.img);
        btnClick = findViewById(R.id.btnClick);

        // 2. Set click listener on button to launch system camera
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Intent to capture image using system camera
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(cameraIntent, CAMERA_REQ_CODE);
            }
        });
    }

    // 3. Callback method called when the camera app returns the result
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Check if result is from camera request and user successfully captured an image
        if (requestCode == CAMERA_REQ_CODE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            if (extras != null && extras.get("data") != null) {
                // Extract photo bitmap thumbnail
                Bitmap bitmap = (Bitmap) extras.get("data");
                // Set bitmap to ImageView (img)
                img.setImageBitmap(bitmap);
            } else {
                Toast.makeText(CameraActivity.this, "Image Not Found", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(CameraActivity.this, "Image Not Found", Toast.LENGTH_SHORT).show();
        }
    }
}
