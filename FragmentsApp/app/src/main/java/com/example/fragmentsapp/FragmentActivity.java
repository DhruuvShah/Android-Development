package com.example.fragmentsapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

/**
 * FragmentActivity: Main Activity hosting dynamic Fragments inside FrameLayout.
 * UI - Logic Connection:
 *   - FrameLayout (frameLayout): Dynamic container where fragments are displayed.
 *   - ImageViews (img1, img2, img3): Click handlers switch current Fragment in FrameLayout using FragmentManager.
 */
public class FragmentActivity extends AppCompatActivity {

    private ImageView img1, img2, img3;

    @SuppressLint("CommitTransaction")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fragment);

        // 1. Link Java ImageViews to layout tab IDs
        img1 = findViewById(R.id.img1);
        img2 = findViewById(R.id.img2);
        img3 = findViewById(R.id.img3);

        // 2. Load initial default fragment (FragmentHomeActivity) into frameLayout
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.frameLayout, new FragmentHomeActivity())
                .commit();

        // 3. Tab 1 Click -> Load Home Fragment
        if (img1 != null) {
            img1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changeFragment(new FragmentHomeActivity());
                }
            });
        }

        // 4. Tab 2 Click -> Load Reel Fragment
        if (img2 != null) {
            img2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changeFragment(new FragmentReelActivity());
                }
            });
        }

        // 5. Tab 3 Click -> Load Send Fragment
        if (img3 != null) {
            img3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    changeFragment(new FragmentSendActivity());
                }
            });
        }
    }

    /**
     * Helper method to dynamically replace the current fragment in FrameLayout.
     * @param fragment The new Fragment instance to show.
     */
    public void changeFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.frameLayout, fragment)
                .commit();
    }
}
