package com.example.collegegolfapp;

import android.os.Bundle;
import android.text.InputType;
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

public class ScoreTrackingActivity extends AppCompatActivity {

    private List<Player> players;
    private int currentHoleIndex = 0;
    private TextView tvHoleNumber;
    private TextView tvTotalScoreSummary;
    private LinearLayout playerContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score_tracking);

        tvHoleNumber = findViewById(R.id.tv_hole_number);
        tvTotalScoreSummary = findViewById(R.id.tv_total_score);
        playerContainer = findViewById(R.id.player_score_container);
        Button btnPrev = findViewById(R.id.btn_prev_hole);
        Button btnNext = findViewById(R.id.btn_next_hole);
        Button btnAddPlayer = findViewById(R.id.btn_add_player);

        players = new ArrayList<>();
        // Start with one player by default
        players.add(new Player("Player 1"));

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

        btnAddPlayer.setOnClickListener(v -> showAddPlayerDialog());
    }

    private void showAddPlayerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Enter Player Name");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (!name.isEmpty()) {
                players.add(new Player(name));
                updateUI();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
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
                int currentScore = player.getScore(currentHoleIndex);
                player.setScore(currentHoleIndex, currentScore - 1);
                scoreText.setText(String.valueOf(player.getScore(currentHoleIndex)));
                updateTotalSummary();
            });

            btnPlus.setOnClickListener(v -> {
                int currentScore = player.getScore(currentHoleIndex);
                player.setScore(currentHoleIndex, currentScore + 1);
                scoreText.setText(String.valueOf(player.getScore(currentHoleIndex)));
                updateTotalSummary();
            });

            // Long click to remove player
            playerView.setOnLongClickListener(v -> {
                new AlertDialog.Builder(this)
                        .setTitle("Remove Player")
                        .setMessage("Are you sure you want to remove " + player.getName() + "?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            players.remove(player);
                            updateUI();
                        })
                        .setNegativeButton("No", null)
                        .show();
                return true;
            });

            playerContainer.addView(playerView);
        }
        updateTotalSummary();
    }

    private void updateTotalSummary() {
        StringBuilder summary = new StringBuilder("Totals: ");
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            summary.append(p.getName()).append(": ").append(p.getTotalScore());
            if (i < players.size() - 1) {
                summary.append(" | ");
            }
        }
        tvTotalScoreSummary.setText(summary.toString());
    }
}
