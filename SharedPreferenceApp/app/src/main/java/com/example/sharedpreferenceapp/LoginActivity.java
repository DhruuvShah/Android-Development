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
 * LoginActivity: Handles user authentication using saved SharedPreferences.
 * UI - Logic Connection:
 *   - EditText (edtEmail, edtpassword): Reads user credentials.
 *   - Button (btnSignIn): Verifies credentials against SharedPreferences and sets IS_LOGIN = true.
 *   - Button (btnSignUp): Opens RegisterActivity to create a new account.
 */
public class LoginActivity extends AppCompatActivity {

    private EditText edtEmail, edtPassword;
    private Button btnSignIn, btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        setContentView(R.layout.activity_login);

        // 1. Access SharedPreferences database named "IMCAD"
        SharedPreferences sharedPreferences = getSharedPreferences("IMCAD", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // 2. Connect Java fields to UI elements in activity_login.xml
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtpassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignUp = findViewById(R.id.btnSignUp);

        // 3. Handle Sign In Button Click
        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = edtEmail.getText().toString().trim();
                String pass = edtPassword.getText().toString().trim();

                // Read registered credentials stored in SharedPreferences
                String spEmail = sharedPreferences.getString("EMAIL", "not found");
                String spPass = sharedPreferences.getString("PASSWORD", "not found");

                // Validation checks
                if (email.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Enter email", Toast.LENGTH_LONG).show();
                } else if (pass.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Enter password", Toast.LENGTH_LONG).show();
                } else {
                    // Check if entered credentials match stored SharedPreferences
                    if (email.equals(spEmail) && pass.equals(spPass)) {
                        Toast.makeText(LoginActivity.this, "Login Successful!", Toast.LENGTH_LONG).show();

                        // Save session state IS_LOGIN = true in SharedPreferences
                        editor.putBoolean("IS_LOGIN", true);
                        editor.apply();

                        // Navigate to HomeActivity
                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, "Invalid email or password", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

        // 4. Handle Sign Up Button Click -> Go to RegisterActivity
        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });
    }
}
