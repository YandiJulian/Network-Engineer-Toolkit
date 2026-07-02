package com.yandiyulyan.nocassistantpro.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.yandiyulyan.nocassistantpro.R;
import com.yandiyulyan.nocassistantpro.fragments.HomeFragment;
import com.yandiyulyan.nocassistantpro.fragments.IncidentFragment;
import com.yandiyulyan.nocassistantpro.fragments.ProfileFragment;
import com.yandiyulyan.nocassistantpro.fragments.ToolsFragment;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        loadFragment(new HomeFragment());

        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_home) {
                fragment = new HomeFragment();
            } else if (item.getItemId() == R.id.nav_incident) {
                fragment = new IncidentFragment();
            } else if (item.getItemId() == R.id.nav_tools) {
                fragment = new ToolsFragment();
            } else if (item.getItemId() == R.id.nav_profile) {
                fragment = new ProfileFragment();
            }

            return loadFragment(fragment);
        });

    }

    private boolean loadFragment(Fragment fragment) {

        if (fragment != null) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frame_container, fragment)
                    .commit();

            return true;
        }

        return false;
    }
}