package com.example.collegegolfapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ProfilesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profiles);

        LinearLayout container = findViewById(R.id.profiles_container);
        List<Profile> profiles = new ArrayList<>();

        // Add Sample Data
        profiles.add(new Profile("John Smith", "Player", "Handicap: +2.4", "Junior at State University. 3-time All-American."));
        profiles.add(new Profile("Coach Dave Wilson", "Coach", "Head Coach", "15 years of experience in collegiate golf. Focused on mental game."));
        profiles.add(new Profile("Sarah Johnson", "Player", "Handicap: 0.2", "Sophomore. Won the regional tournament last season."));
        profiles.add(new Profile("Coach Maria Rodriguez", "Coach", "Assistant Coach", "Former pro player. Specialist in short game and putting."));

        LayoutInflater inflater = LayoutInflater.from(this);
        for (Profile profile : profiles) {
            View itemView = inflater.inflate(R.layout.item_profile, container, false);

            TextView nameTxt = itemView.findViewById(R.id.profile_name);
            TextView typeTxt = itemView.findViewById(R.id.profile_type);
            TextView detailTxt = itemView.findViewById(R.id.profile_detail);
            TextView bioTxt = itemView.findViewById(R.id.profile_bio);

            nameTxt.setText(profile.getName());
            typeTxt.setText(profile.getType());
            detailTxt.setText(profile.getDetail());
            bioTxt.setText(profile.getBio());

            container.addView(itemView);
        }
    }
}
