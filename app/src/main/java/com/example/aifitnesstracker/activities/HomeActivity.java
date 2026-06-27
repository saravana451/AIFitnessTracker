package com.example.aifitnesstracker.activities;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.widget.TextView;
import com.example.aifitnesstracker.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        TextView txtName = findViewById(R.id.txtName);

        SharedPreferences preferences = getSharedPreferences("UserProfile", MODE_PRIVATE);

        String name = preferences.getString("name", "User");

        txtName.setText(name);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        bottomNavigation.setSelectedItemId(R.id.nav_home);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if(item.getItemId()==R.id.nav_home){
                return true;
            }

            if(item.getItemId()==R.id.nav_workout){
                startActivity(new Intent(HomeActivity.this, WorkoutActivity.class));
                return true;
            }

            if(item.getItemId()==R.id.nav_progress){
                startActivity(new Intent(HomeActivity.this, ProgressActivity.class));
                return true;
            }

            if(item.getItemId()==R.id.nav_profile){
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
                return true;
            }

            return false;
        });

    }
}