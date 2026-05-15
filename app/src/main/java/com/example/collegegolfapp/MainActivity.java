package com.example.collegegolfapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnScoreTracking = findViewById(R.id.btn_score_tracking);
        Button btnPuttingPractice = findViewById(R.id.btn_putting_practice);
        Button btnGolfDrills = findViewById(R.id.btn_golf_drills);
        Button btnProfiles = findViewById(R.id.btn_profiles);

        btnScoreTracking.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ScoreTrackingActivity.class);
            startActivity(intent);
        });

        btnPuttingPractice.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PuttingPracticeActivity.class);
            startActivity(intent);
        });

        btnGolfDrills.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GolfDrillsActivity.class);
            startActivity(intent);
        });

        btnProfiles.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfilesActivity.class);
            startActivity(intent);
        });
    }
}
