package com.example.sharedpreferenceapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * RegisterActivity: Saves user registration details directly into SharedPreferences.
 * UI - Logic Connection:
 *   - EditText (edtFirstname, edtLastname, edtEmail, edtPassword): Collect user inputs.
 *   - Button (btnSubmit): Writes user fields into SharedPreferences using editor.putString() and navigates to LoginActivity.
 */
public class RegisterActivity extends AppCompatActivity {

    private EditText edtfname, edtlname, edtemail, edtpassword;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        setContentView(R.layout.activity_register);

        // 1. Link Java fields to layout EditText elements
        edtfname = findViewById(R.id.edtFirstname);
        edtlname = findViewById(R.id.edtLastname);
        edtemail = findViewById(R.id.edtEmail);
        edtpassword = findViewById(R.id.edtPassword);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 2. Open SharedPreferences editor for "IMCAD"
        SharedPreferences sharedPreferences = getSharedPreferences("IMCAD", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // 3. Register button click listener
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String fName = edtfname.getText().toString().trim();
                String lName = edtlname.getText().toString().trim();
                String email = edtemail.getText().toString().trim();
                String pass = edtpassword.getText().toString().trim();

                if (fName.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please enter your first name", Toast.LENGTH_LONG).show();
                } else if (lName.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please enter your last name", Toast.LENGTH_LONG).show();
                } else if (email.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please enter your email", Toast.LENGTH_LONG).show();
                } else if (pass.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Please enter your password", Toast.LENGTH_LONG).show();
                } else {
                    // Save user credentials into SharedPreferences key-value pairs
                    editor.putString("FNAME", fName);
                    editor.putString("LNAME", lName);
                    editor.putString("EMAIL", email);
                    editor.putString("PASSWORD", pass);
                    editor.apply();

                    Toast.makeText(RegisterActivity.this, "Registration Successful!", Toast.LENGTH_LONG).show();

                    // Open LoginActivity
                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                    finish();
                }
            }
        });
    }
}
