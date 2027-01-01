package com.mythilinumberquestai;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.widget.EditText;
import android.widget.Toast;

public class ProfileActivity extends AppCompatActivity {

    TextView tvPlayerName;
    TextView tvTotalScore;
    TextView tvHighScore;
    TextView tvGamesPlayed;
    TextView tvWins;
    TextView tvLosses;
    TextView tvWinRate;
    Button btnProfileBack;
    Button btnEditName;

    ScoreManager scoreManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_profile);

        tvPlayerName = findViewById(R.id.tvPlayerName);
        tvTotalScore = findViewById(R.id.tvTotalScore);
        tvHighScore = findViewById(R.id.tvHighScore);
        tvGamesPlayed = findViewById(R.id.tvGamesPlayed);
        tvWins = findViewById(R.id.tvWins);
        tvLosses = findViewById(R.id.tvLosses);
        tvWinRate = findViewById(R.id.tvWinRate);
        btnProfileBack = findViewById(R.id.btnProfileBack);
        btnEditName = findViewById(R.id.btnEditName);

        scoreManager = new ScoreManager(this);

        SharedPreferences preferences =
                getSharedPreferences("Settings", MODE_PRIVATE);

        String playerName =
                preferences.getString("PlayerName", "Player");

        int totalScore = scoreManager.getTotalScore();
        int highScore = scoreManager.getHighScore();
        int gamesPlayed = scoreManager.getGamesPlayed();
        int wins = scoreManager.getWins();
        int losses = scoreManager.getLosses();

        int winRate = 0;

        if (gamesPlayed > 0) {
            winRate = (wins * 100) / gamesPlayed;
        }

        tvPlayerName.setText("👤 " + playerName);
        btnEditName.setOnClickListener(v -> {

            EditText input = new EditText(ProfileActivity.this);
            input.setSingleLine(true);
            input.setHint("Enter your name");
            input.setText(
                    getSharedPreferences("Settings", MODE_PRIVATE)
                            .getString("PlayerName", "")
            );

            new AlertDialog.Builder(ProfileActivity.this)
                    .setTitle("✏️ Edit Player Name")
                    .setMessage("Enter your new player name")
                    .setView(input)
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .setPositiveButton("Save", (dialog, which) -> {

                        String newName = input.getText().toString().trim();

                        if (newName.isEmpty()) {
                            Toast.makeText(
                                    ProfileActivity.this,
                                    "Name cannot be empty!",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        if (newName.length() > 20) {
                            Toast.makeText(
                                    ProfileActivity.this,
                                    "Name must be 20 characters or less!",
                                    Toast.LENGTH_SHORT
                            ).show();
                            return;
                        }

                        getSharedPreferences("Settings", MODE_PRIVATE)
                                .edit()
                                .putString("PlayerName", newName)
                                .apply();

                        tvPlayerName.setText("👤 " + newName);

                        Toast.makeText(
                                ProfileActivity.this,
                                "Name saved successfully!",
                                Toast.LENGTH_SHORT
                        ).show();
                    })
                    .show();
        });
        tvTotalScore.setText("⭐ Total Score: " + totalScore);
        tvHighScore.setText("🏆 High Score: " + highScore);
        tvGamesPlayed.setText("🎮 Games Played: " + gamesPlayed);
        tvWins.setText("✅ Wins: " + wins);
        tvLosses.setText("❌ Losses: " + losses);
        tvWinRate.setText("📈 Win Rate: " + winRate + "%");

        btnProfileBack.setOnClickListener(v -> finish());
    }
}