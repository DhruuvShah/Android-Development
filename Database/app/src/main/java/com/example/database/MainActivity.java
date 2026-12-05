package com.example.database;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity: Dashboard / Menu activity for the SQLite Database application.
 * UI - Logic Connection:
 *   - Button (btnGoInsert): Navigates to DatabaseActivity for inserting records.
 *   - Button (btnGoView): Navigates to ViewDataActivity for listing all records.
 *   - Button (btnGoUpdateDelete): Navigates to UpdateDeleteActivity for editing/deleting records.
 */
public class MainActivity extends AppCompatActivity {

    private Button btnGoInsert, btnGoView, btnGoUpdateDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. Link Java variables to layout button IDs
        btnGoInsert = findViewById(R.id.btnGoInsert);
        btnGoView = findViewById(R.id.btnGoView);
        btnGoUpdateDelete = findViewById(R.id.btnGoUpdateDelete);

        // 2. Open Insert Record Activity
        btnGoInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DatabaseActivity.class));
            }
        });

        // 3. Open View Data Activity
        btnGoView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ViewDataActivity.class));
            }
        });

        // 4. Open Update / Delete Activity
        btnGoUpdateDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, UpdateDeleteActivity.class));
            }
        });
    }
}
