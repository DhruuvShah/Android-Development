package com.example.register;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * HomeActivity: Displays user profile information received from LoginActivity.
 * UI - Logic Connection:
 *   - TextViews (tvFullName, tvEmail, tvMobile): Display string values extracted from Intent Extras.
 */
public class HomeActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 1. Link TextViews to layout XML elements
        TextView tvFullName = findViewById(R.id.tvFullName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvMobile = findViewById(R.id.tvMobile);

        // 2. Extract string values sent via Intent Extras
        Intent intent = getIntent();
        String fName = intent.getStringExtra("FIRST_NAME");
        String lName = intent.getStringExtra("LAST_NAME");
        String email = intent.getStringExtra("EMAIL");
        String mobile = intent.getStringExtra("MOBILE");

        // Null safety checks
        if (fName == null) fName = "No First Name Provided";
        if (lName == null) lName = "No Last Name Provided";
        if (email == null) email = "No Email Provided";
        if (mobile == null) mobile = "No Mobile Provided";

        // 3. Set text on UI TextViews
        tvFullName.setText(fName + " " + lName);
        tvEmail.setText(email);
        tvMobile.setText(mobile);
    }
}
