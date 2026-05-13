package com.example.collegegolfapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private LinearLayout playerContainer;
    private List<Player> players;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playerContainer = findViewById(R.id.player_container);
        players = new ArrayList<>();

        // Initialize with some sample players
        players.add(new Player("Player 1", 0));
        players.add(new Player("Player 2", 0));
        players.add(new Player("Player 3", 0));
        players.add(new Player("Player 4", 0));

        populatePlayerList();
    }

    private void populatePlayerList() {
        playerContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Player player : players) {
            View playerView = inflater.inflate(R.layout.item_player, playerContainer, false);

            TextView nameText = playerView.findViewById(R.id.player_name);
            TextView scoreText = playerView.findViewById(R.id.player_score);
            Button btnMinus = playerView.findViewById(R.id.btn_minus);
            Button btnPlus = playerView.findViewById(R.id.btn_plus);

            nameText.setText(player.getName());
            scoreText.setText(String.valueOf(player.getScore()));

            btnMinus.setOnClickListener(v -> {
                player.setScore(player.getScore() - 1);
                scoreText.setText(String.valueOf(player.getScore()));
            });

            btnPlus.setOnClickListener(v -> {
                player.setScore(player.getScore() + 1);
                scoreText.setText(String.valueOf(player.getScore()));
            });

            playerContainer.addView(playerView);
        }
    }
}
