package com.jg.imca_d_new;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

/**
 * ListViewActivity: Demonstrates how to populate a ListView using ArrayAdapter and handle item click events.
 * UI - Logic Connection:
 *   - ListView (lvCountry): Binds to string array via ArrayAdapter(this, android.R.layout.simple_list_item_1, country).
 *   - setOnItemClickListener: Displays Toast message showing selected item name.
 */
public class ListViewActivity extends AppCompatActivity {

    private ListView Objlistview;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view);

        // 1. Connect Java ListView reference to layout ID (lvCountry)
        Objlistview = findViewById(R.id.lvCountry);

        // 2. Data source: String array of country names
        String[] country = {
                "India", "USA", "Russia", "China",
                "Japan", "Germany", "France", "Canada",
                "Australia", "Brazil", "UK", "Italy"
        };

        // 3. Create ArrayAdapter to bind String array data to default Android simple list item layout
        ArrayAdapter<String> arrayadapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                country
        );

        // 4. Set the adapter on the ListView
        Objlistview.setAdapter(arrayadapter);

        // 5. Item Click Listener: Triggers when user clicks any country in the list
        Objlistview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                // Get name of clicked country using array position index
                String name = country[position];

                // Display Toast notification with selected country name
                Toast.makeText(ListViewActivity.this, "Selected: " + name, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
