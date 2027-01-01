package com.mythilinumberquestai;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LeaderboardActivity extends AppCompatActivity {

    TextView tvLeaderboardMessage;
    Button btnLeaderboardBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_leaderboard);

        tvLeaderboardMessage =
                findViewById(R.id.tvLeaderboardMessage);

        btnLeaderboardBack =
                findViewById(R.id.btnLeaderboardBack);

        SharedPreferences preferences =
                getSharedPreferences("Settings", MODE_PRIVATE);

        String playerName =
                preferences.getString("PlayerName", "Player");

        ScoreManager scoreManager = new ScoreManager(this);

        int totalScore = scoreManager.getTotalScore();

        tvLeaderboardMessage.setText(
                "🥇 Rank: 1\n\n" +
                        "👤 Player: " + playerName + "\n\n" +
                        "⭐ Total Score: " + totalScore
        );

        btnLeaderboardBack.setOnClickListener(v -> finish());
    }
}