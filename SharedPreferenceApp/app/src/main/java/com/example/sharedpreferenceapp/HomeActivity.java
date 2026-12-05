package com.example.sharedpreferenceapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * HomeActivity: Dashboard screen displayed when user is logged in.
 * UI - Logic Connection:
 *   - TextView (txtTitle): Reads user name from SharedPreferences and displays it.
 *   - Button (btnLogout): Clears SharedPreferences session and redirects user back to LoginActivity.
 */
public class HomeActivity extends AppCompatActivity {

    private TextView txtTitle;
    private Button btnLogout;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        txtTitle = findViewById(R.id.txtTitle);
        btnLogout = findViewById(R.id.btnLogout);

        // 1. Read stored SharedPreferences user name
        SharedPreferences sharedPreferences = getSharedPreferences("IMCAD", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        String fName = sharedPreferences.getString("FNAME", "User");
        String lName = sharedPreferences.getString("LNAME", "");

        // 2. Set user full name on TextView
        txtTitle.setText(fName + " " + lName);

        // 3. Logout click listener: clear SharedPreferences and redirect to LoginActivity
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Clear all session data from SharedPreferences
                editor.clear();
                editor.apply();

                // Redirect to LoginActivity and close all preceding activities
                startActivity(new Intent(HomeActivity.this, LoginActivity.class));
                finishAffinity();
            }
        });
    }
}
