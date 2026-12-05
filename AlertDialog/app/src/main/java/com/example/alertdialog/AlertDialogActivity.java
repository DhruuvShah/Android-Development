package com.example.alertdialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * AlertDialogActivity: Demonstrates how to create and show an AlertDialog in Android.
 * UI - Logic Connection:
 *   - Button (btnDialog) defined in activity_alert_dialog.xml triggers onClick listener.
 *   - AlertDialog.Builder configures Icon, Title, Message, and Action Buttons (Positive, Negative, Neutral).
 */
public class AlertDialogActivity extends AppCompatActivity {

    // UI View Reference
    private Button btnAlertDialog;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_alert_dialog);

        // 1. Connect Java object to UI Button via XML ID (btnDialog)
        btnAlertDialog = findViewById(R.id.btnDialog);

        // 2. Set Click Listener on the Button to launch the Alert Dialog
        btnAlertDialog.setOnClickListener(view -> {

            // Create AlertDialog Builder instance
            AlertDialog.Builder builder = new AlertDialog.Builder(AlertDialogActivity.this);

            // Configure Dialog properties
            builder.setIcon(R.drawable.outline_frame_person_24); // Set dialog icon
            builder.setTitle("WhatsApp Break Alert");            // Set dialog title
            builder.setMessage("Do you want to take a break?");   // Set message content

            // Positive Button ("Yes")
            builder.setPositiveButton("Yes", (dialogInterface, i) -> {
                Toast.makeText(AlertDialogActivity.this, "Not Allowed", Toast.LENGTH_LONG).show();
                dialogInterface.dismiss();
            });

            // Negative Button ("No")
            builder.setNegativeButton("No", (dialogInterface, i) -> {
                Toast.makeText(AlertDialogActivity.this, "Allowed", Toast.LENGTH_LONG).show();
                dialogInterface.dismiss();
            });

            // Neutral Button ("Later")
            builder.setNeutralButton("Later", (dialogInterface, i) -> {
                Toast.makeText(AlertDialogActivity.this, "Allow later", Toast.LENGTH_LONG).show();
                dialogInterface.dismiss();
            });

            // Create and display the alert dialog on screen
            builder.show();
        });
    }
}
