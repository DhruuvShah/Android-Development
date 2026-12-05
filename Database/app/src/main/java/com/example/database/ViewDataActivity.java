package com.example.database;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * ViewDataActivity: Reads and displays all records from SQLite 'emp' table.
 * UI - Logic Connection:
 *   - TextView (txtData): Displays concatenated string of all database records fetched via Cursor.
 *   - ImageView (btnBack): Closes current activity to go back.
 *   - Button (btnEdit): Opens UpdateDeleteActivity.
 */
public class ViewDataActivity extends AppCompatActivity {

    private TextView txtData;
    private ImageView btnBack;
    private Button btnEdit;
    private SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_data);

        // 1. Connect Java objects to layout views
        txtData = findViewById(R.id.txtData);
        btnBack = findViewById(R.id.btnBack);
        btnEdit = findViewById(R.id.btnEdit);

        // 2. Fetch and display database records
        loadDatabaseData();

        // 3. Back navigation listener
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // 4. Open Update/Delete Activity
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ViewDataActivity.this, UpdateDeleteActivity.class));
            }
        });
    }

    /**
     * Executes SELECT * SQL query and formats cursor results into txtData TextView.
     */
    private void loadDatabaseData() {
        db = openOrCreateDatabase("mydb", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS emp(id INTEGER PRIMARY KEY AUTOINCREMENT, name Text, email Text)");

        Cursor cursor = db.rawQuery("SELECT * FROM emp", null);
        StringBuilder data = new StringBuilder();

        while (cursor.moveToNext()) {
            data.append("ID: ").append(cursor.getInt(0)).append("\n");
            data.append("NAME: ").append(cursor.getString(1)).append("\n");
            data.append("EMAIL: ").append(cursor.getString(2)).append("\n\n");
        }
        cursor.close();

        if (data.length() == 0) {
            txtData.setText("No records found.");
        } else {
            txtData.setText(data.toString());
        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        // Refresh display data when user returns from update/delete activity
        loadDatabaseData();
    }
}
