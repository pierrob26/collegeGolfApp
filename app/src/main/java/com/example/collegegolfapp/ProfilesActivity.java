package com.example.collegegolfapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ProfilesActivity extends AppCompatActivity {

    private List<Profile> profiles;
    private LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profiles);

        container = findViewById(R.id.profiles_container);
        Button btnAddProfile = findViewById(R.id.btn_add_profile);
        
        profiles = new ArrayList<>();

        // Add Initial Sample Data
        profiles.add(new Profile("John Smith", "Player", "Handicap: +2.4", "Junior at State University. 3-time All-American."));
        profiles.add(new Profile("Coach Dave Wilson", "Coach", "Head Coach", "15 years of experience in collegiate golf. Focused on mental game."));
        profiles.add(new Profile("Sarah Johnson", "Player", "Handicap: 0.2", "Sophomore. Won the regional tournament last season."));
        profiles.add(new Profile("Coach Maria Rodriguez", "Coach", "Assistant Coach", "Former pro player. Specialist in short game and putting."));

        refreshList();

        btnAddProfile.setOnClickListener(v -> showProfileDialog(null));
    }

    private void refreshList() {
        container.removeAllViews();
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

            // Click to Edit
            itemView.setOnClickListener(v -> showProfileDialog(profile));

            // Long click to Delete
            itemView.setOnLongClickListener(v -> {
                new AlertDialog.Builder(this)
                        .setTitle("Delete Profile")
                        .setMessage("Are you sure you want to delete " + profile.getName() + "?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            profiles.remove(profile);
                            refreshList();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
                return true;
            });

            container.addView(itemView);
        }
    }

    private void showProfileDialog(Profile profileToEdit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(profileToEdit == null ? "Add Profile" : "Edit Profile");

        View view = getLayoutInflater().inflate(R.layout.dialog_edit_profile, null);
        EditText editName = view.findViewById(R.id.edit_name);
        EditText editType = view.findViewById(R.id.edit_type);
        EditText editDetail = view.findViewById(R.id.edit_detail);
        EditText editBio = view.findViewById(R.id.edit_bio);

        if (profileToEdit != null) {
            editName.setText(profileToEdit.getName());
            editType.setText(profileToEdit.getType());
            editDetail.setText(profileToEdit.getDetail());
            editBio.setText(profileToEdit.getBio());
        }

        builder.setView(view);

        builder.setPositiveButton(profileToEdit == null ? "Add" : "Save", (dialog, which) -> {
            String name = editName.getText().toString().trim();
            String type = editType.getText().toString().trim();
            String detail = editDetail.getText().toString().trim();
            String bio = editBio.getText().toString().trim();

            if (!name.isEmpty()) {
                if (profileToEdit == null) {
                    profiles.add(new Profile(name, type, detail, bio));
                } else {
                    profileToEdit.setName(name);
                    profileToEdit.setType(type);
                    profileToEdit.setDetail(detail);
                    profileToEdit.setBio(bio);
                }
                refreshList();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
