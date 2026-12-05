package com.example.database;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * UpdateDeleteActivity: Allows searching by ID, updating, or deleting SQLite records.
 * UI - Logic Connection:
 *   - EditText (edtID, edtName, edtEmail): Used for record search ID and editing record details.
 *   - Button (btnSearch): Performs SELECT query for given ID.
 *   - Button (btnUpdate): Performs UPDATE SQL query.
 *   - Button (btnDelete): Performs DELETE SQL query.
 */
public class UpdateDeleteActivity extends AppCompatActivity {

    private EditText edtID, edtName, edtEmail;
    private Button btnSearch, btnUpdate, btnDelete;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_delete);

        // 1. Connect Java elements to layout XML views
        edtID = findViewById(R.id.edtID);
        edtEmail = findViewById(R.id.edtEmail);
        edtName = findViewById(R.id.edtName);
        btnSearch = findViewById(R.id.btnSearch);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        // 2. Initialize Database
        db = openOrCreateDatabase("mydb", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS emp(id INTEGER PRIMARY KEY AUTOINCREMENT, name Text, email Text)");

        // 3. Search Record by ID
        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtID.getText().toString().isEmpty()) {
                    Toast.makeText(UpdateDeleteActivity.this, "Enter ID", Toast.LENGTH_SHORT).show();
                } else {
                    Cursor cursor = db.rawQuery("SELECT * FROM emp WHERE id=?", new String[]{edtID.getText().toString()});

                    if (cursor.moveToNext()) {
                        edtName.setText(cursor.getString(1));
                        edtEmail.setText(cursor.getString(2));
                    } else {
                        Toast.makeText(UpdateDeleteActivity.this, "Record not found", Toast.LENGTH_SHORT).show();
                    }
                    cursor.close();
                }
            }
        });

        // 4. Update Record in Database
        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtID.getText().toString().isEmpty()) {
                    Toast.makeText(UpdateDeleteActivity.this, "Enter ID", Toast.LENGTH_SHORT).show();
                } else if (edtName.getText().toString().isEmpty()) {
                    Toast.makeText(UpdateDeleteActivity.this, "Enter Name", Toast.LENGTH_SHORT).show();
                } else if (edtEmail.getText().toString().isEmpty()) {
                    Toast.makeText(UpdateDeleteActivity.this, "Enter Email", Toast.LENGTH_SHORT).show();
                } else {
                    db.execSQL("UPDATE emp SET name=?, email=? WHERE id=?", new String[]{
                            edtName.getText().toString(),
                            edtEmail.getText().toString(),
                            edtID.getText().toString()
                    });

                    Toast.makeText(UpdateDeleteActivity.this, "Record Updated", Toast.LENGTH_SHORT).show();

                    edtID.setText("");
                    edtName.setText("");
                    edtEmail.setText("");
                }
            }
        });

        // 5. Delete Record from Database
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edtID.getText().toString().isEmpty()) {
                    Toast.makeText(UpdateDeleteActivity.this, "Enter ID", Toast.LENGTH_SHORT).show();
                } else {
                    db.execSQL("DELETE FROM emp WHERE id=?", new String[]{edtID.getText().toString()});

                    Toast.makeText(UpdateDeleteActivity.this, "Record Deleted", Toast.LENGTH_SHORT).show();

                    edtID.setText("");
                    edtName.setText("");
                    edtEmail.setText("");
                }
            }
        });
    }
}
