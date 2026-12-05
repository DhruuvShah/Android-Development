package com.example.calculator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/**
 * MainActivity: Simple Calculator Activity.
 * UI - Logic Connection:
 *   - EditText (etNum1, etNum2): Reads user number inputs.
 *   - TextView (tvResult): Displays final calculated result or error.
 *   - Buttons (btnAdd, btnSub, btnMul, btnDiv, btnClear): Perform corresponding math operations on click.
 */
public class MainActivity extends AppCompatActivity {

    // UI View References
    private EditText etNum1, etNum2;
    private TextView tvResult;
    private Button btnAdd, btnSub, btnMul, btnDiv, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. Initialize views by linking Java objects to XML element IDs
        initViews();

        // 2. Setup click listeners for operation and clear buttons
        setupListeners();
    }

    /**
     * Finds and assigns layout views to Java member variables.
     */
    private void initViews() {
        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnClear = findViewById(R.id.btnClear);
    }

    /**
     * Binds onClick events to trigger calculation logic or reset fields.
     */
    private void setupListeners() {
        // Math Operation buttons trigger calculate(operator)
        btnAdd.setOnClickListener(v -> calculate("+"));
        btnSub.setOnClickListener(v -> calculate("-"));
        btnMul.setOnClickListener(v -> calculate("×"));
        btnDiv.setOnClickListener(v -> calculate("÷"));

        // Clear button resets inputs and result text to default
        btnClear.setOnClickListener(v -> {
            etNum1.setText("");
            etNum2.setText("");
            tvResult.setText("0");
            etNum1.requestFocus();
        });
    }

    /**
     * Reads input strings, validates empty fields & division by zero, performs math, and updates tvResult.
     */
    @SuppressLint("SetTextI18n")
    private void calculate(String operator) {
        String sNum1 = etNum1.getText() != null ? etNum1.getText().toString().trim() : "";
        String sNum2 = etNum2.getText() != null ? etNum2.getText().toString().trim() : "";

        // 1. Validation check for empty first input
        if (TextUtils.isEmpty(sNum1)) {
            etNum1.setError("Please enter a number");
            Toast.makeText(this, "First number is required", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Validation check for empty second input
        if (TextUtils.isEmpty(sNum2)) {
            etNum2.setError("Please enter a number");
            Toast.makeText(this, "Second number is required", Toast.LENGTH_SHORT).show();
            return;
        }

        double num1, num2;
        try {
            num1 = Double.parseDouble(sNum1);
            num2 = Double.parseDouble(sNum2);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
            return;
        }

        double result;

        // 3. Calculation logic based on selected operator
        if (operator.equals("+")) {
            result = num1 + num2;
        } else if (operator.equals("-")) {
            result = num1 - num2;
        } else if (operator.equals("*") || operator.equals("×")) {
            result = num1 * num2;
        } else if (operator.equals("/") || operator.equals("÷")) {
            if (num2 == 0.0) {
                Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                tvResult.setText("Error");
                return;
            } else {
                result = num1 / num2;
            }
        } else {
            result = num1 + num2;
        }

        // 4. Update the UI Result TextView (tvResult)
        if (result == (long) result) {
            tvResult.setText(String.format(Locale.getDefault(), "%d", (long) result));
        } else {
            tvResult.setText(String.format(Locale.getDefault(), "%.4f", result));
        }
    }
}
