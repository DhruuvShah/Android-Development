package com.example.database;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * DatabaseActivity: Handles inserting new records into SQLite database.
 * UI - Logic Connection:
 *   - EditText (edtName, edtEmail): Collect user input values.
 *   - Button (btnInsert): Executes SQL INSERT query.
 *   - Button (btnView): Navigates to ViewDataActivity to inspect table data.
 */
public class DatabaseActivity extends AppCompatActivity {

    private EditText edtName, edtEmail;
    private Button btnInsert, btnView;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_database_acitvity);

        // 1. Connect Java variables to layout elements
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);

        // 2. Open or create SQLite Database "mydb" and create "emp" table if absent
        db = openOrCreateDatabase("mydb", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS emp(id INTEGER PRIMARY KEY AUTOINCREMENT, name Text, email Text)");

        // 3. Handle Insert Record button click
        btnInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edtName.getText().toString().isEmpty()) {
                    Toast.makeText(DatabaseActivity.this, "Please Enter Name", Toast.LENGTH_SHORT).show();
                } else if (edtEmail.getText().toString().isEmpty()) {
                    Toast.makeText(DatabaseActivity.this, "Please Enter Email", Toast.LENGTH_SHORT).show();
                } else {
                    String name = edtName.getText().toString();
                    String email = edtEmail.getText().toString();

                    // Execute INSERT SQL statement using parameterized query
                    db.execSQL("INSERT INTO emp(name,email) VALUES(?,?)", new String[]{name, email});
                    Toast.makeText(DatabaseActivity.this, "Record Inserted", Toast.LENGTH_SHORT).show();

                    // Clear input fields
                    edtName.setText("");
                    edtEmail.setText("");
                }
            }
        });

        // 4. Handle View Records button click
        btnView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(DatabaseActivity.this, ViewDataActivity.class));
            }
        });
    }
}
