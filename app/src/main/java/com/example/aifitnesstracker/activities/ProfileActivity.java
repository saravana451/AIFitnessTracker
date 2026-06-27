package com.example.aifitnesstracker.activities;
import android.content.Intent;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AppCompatActivity;

import com.example.aifitnesstracker.R;
import android.widget.RadioGroup;
import android.content.SharedPreferences;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.EditText;

public class ProfileActivity extends AppCompatActivity {

    Button btnSave;
    EditText etName, etAge, etHeight, etWeight;
    Spinner spGoal;
    RadioGroup radioGender;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etHeight = findViewById(R.id.etHeight);
        etWeight = findViewById(R.id.etWeight);

        spGoal = findViewById(R.id.spGoal);
        radioGender = findViewById(R.id.radioGender);

        btnSave = findViewById(R.id.btnSave);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);

        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                startActivity(new Intent(ProfileActivity.this, HomeActivity.class));
                finish();
                return true;
            }

            if (item.getItemId() == R.id.nav_workout) {
                startActivity(new Intent(ProfileActivity.this, WorkoutActivity.class));
                finish();
                return true;
            }

            if (item.getItemId() == R.id.nav_progress) {
                startActivity(new Intent(ProfileActivity.this, ProgressActivity.class));
                finish();
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                return true;
            }

            return false;
        });

        btnSave = findViewById(R.id.btnSave);
        String[] goals = {
                "Lose Weight",
                "Gain Muscle",
                "Maintain Fitness"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                goals
        );

        spGoal.setAdapter(adapter);
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String age = etAge.getText().toString().trim();
            String height = etHeight.getText().toString().trim();
            String weight = etWeight.getText().toString().trim();
            String goal = spGoal.getSelectedItem().toString();

            int selectedGenderId = radioGender.getCheckedRadioButtonId();
            String gender = "";

            if (selectedGenderId != -1) {
                RadioButton rb = findViewById(selectedGenderId);
                gender = rb.getText().toString();
            }

            SharedPreferences preferences = getSharedPreferences("UserProfile", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();

            editor.putString("name", name);
            editor.putString("age", age);
            editor.putString("height", height);
            editor.putString("weight", weight);
            editor.putString("gender", gender);
            editor.putString("goal", goal);

            editor.apply();

            Toast.makeText(ProfileActivity.this,
                    "Profile Saved Successfully!",
                    Toast.LENGTH_SHORT).show();
        });

    }
}