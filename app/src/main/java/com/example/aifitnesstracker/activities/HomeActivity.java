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
        TextView txtBMI = findViewById(R.id.txtBMI);
        TextView txtCalories = findViewById(R.id.txtCalories);
        TextView txtWater = findViewById(R.id.txtWater);
        TextView txtProtein = findViewById(R.id.txtProtein);

        SharedPreferences preferences = getSharedPreferences("UserProfile", MODE_PRIVATE);

        String name = preferences.getString("name", "User");
        float height = Float.parseFloat(preferences.getString("height", "0"));
        float weight = Float.parseFloat(preferences.getString("weight", "0"));
        String age = preferences.getString("age","0");
        String gender = preferences.getString("gender","");

        txtName.setText(name);
        if (height > 0 && weight > 0) {

            float bmi = weight / ((height / 100) * (height / 100));

            txtBMI.setText(String.format("%.2f", bmi));

        }
        if(height > 0 && weight > 0 && !age.equals("0")){

            int ageInt = Integer.parseInt(age);

            double calories;

            if(gender.equalsIgnoreCase("Male")){
                calories = (10 * weight) + (6.25 * height) - (5 * ageInt) + 5;
            }else{
                calories = (10 * weight) + (6.25 * height) - (5 * ageInt) - 161;
            }

            txtCalories.setText((int) calories + " kcal");
        }
        double water = (weight * 35) / 1000.0;

        txtWater.setText(String.format("%.1f L", water));

        double protein;

        if (preferences.getString("goal", "").equals("Gain Muscle")) {
            protein = weight * 2.0;
        }
        else if (preferences.getString("goal", "").equals("Lose Weight")) {
            protein = weight * 1.8;
        }
        else {
            protein = weight * 1.6;
        }

        txtProtein.setText((int) protein + " g");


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