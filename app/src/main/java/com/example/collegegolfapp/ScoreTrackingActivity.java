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

public class ScoreTrackingActivity extends AppCompatActivity {

    private List<Player> players;
    private int currentHoleIndex = 0;
    private TextView tvHoleNumber;
    private TextView tvTotalScore;
    private LinearLayout playerContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score_tracking);

        tvHoleNumber = findViewById(R.id.tv_hole_number);
        tvTotalScore = findViewById(R.id.tv_total_score);
        playerContainer = findViewById(R.id.player_score_container);
        Button btnPrev = findViewById(R.id.btn_prev_hole);
        Button btnNext = findViewById(R.id.btn_next_hole);

        players = new ArrayList<>();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));

        updateUI();

        btnPrev.setOnClickListener(v -> {
            if (currentHoleIndex > 0) {
                currentHoleIndex--;
                updateUI();
            }
        });

        btnNext.setOnClickListener(v -> {
            if (currentHoleIndex < 17) {
                currentHoleIndex++;
                updateUI();
            }
        });
    }

    private void updateUI() {
        tvHoleNumber.setText("Hole " + (currentHoleIndex + 1));
        playerContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Player player : players) {
            View playerView = inflater.inflate(R.layout.item_player, playerContainer, false);

            TextView nameText = playerView.findViewById(R.id.player_name);
            TextView scoreText = playerView.findViewById(R.id.player_score);
            Button btnMinus = playerView.findViewById(R.id.btn_minus);
            Button btnPlus = playerView.findViewById(R.id.btn_plus);

            nameText.setText(player.getName());
            scoreText.setText(String.valueOf(player.getScore(currentHoleIndex)));

            btnMinus.setOnClickListener(v -> {
                player.setScore(currentHoleIndex, player.getScore(currentHoleIndex) - 1);
                scoreText.setText(String.valueOf(player.getScore(currentHoleIndex)));
                updateTotal();
            });

            btnPlus.setOnClickListener(v -> {
                player.setScore(currentHoleIndex, player.getScore(currentHoleIndex) + 1);
                scoreText.setText(String.valueOf(player.getScore(currentHoleIndex)));
                updateTotal();
            });

            playerContainer.addView(playerView);
        }
        updateTotal();
    }

    private void updateTotal() {
        // Just show Player 1's total for now as an example
        if (!players.isEmpty()) {
            tvTotalScore.setText("Player 1 Total: " + players.get(0).getTotalScore());
        }
    }
}
