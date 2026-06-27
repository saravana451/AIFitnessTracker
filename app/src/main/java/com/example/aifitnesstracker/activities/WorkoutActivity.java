package com.example.aifitnesstracker.activities;

import android.content.Intent;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.aifitnesstracker.R;

public class WorkoutActivity extends AppCompatActivity {

    Button btnFinishWorkout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout);
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);

        bottomNavigation.setSelectedItemId(R.id.nav_workout);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                startActivity(new Intent(WorkoutActivity.this, HomeActivity.class));
                finish();
                return true;
            }

            if (item.getItemId() == R.id.nav_workout) {
                return true;
            }

            if (item.getItemId() == R.id.nav_progress) {
                startActivity(new Intent(WorkoutActivity.this, ProgressActivity.class));
                finish();
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                startActivity(new Intent(WorkoutActivity.this, ProfileActivity.class));
                finish();
                return true;
            }

            return false;
        });

        btnFinishWorkout = findViewById(R.id.btnFinishWorkout);

        btnFinishWorkout.setOnClickListener(v -> {

            Toast.makeText(
                    WorkoutActivity.this,
                    "Workout Completed! 💪",
                    Toast.LENGTH_SHORT
            ).show();

        });

    }
}