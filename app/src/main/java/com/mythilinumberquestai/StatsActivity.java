package com.mythilinumberquestai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class StatsActivity extends AppCompatActivity {

    TextView tvGamesPlayed, tvWins, tvLosses, tvTotalScore, tvHighScore;
    TextView tvEasyStats, tvMediumStats, tvHardStats;
    TextView tvEasyWinRate, tvMediumWinRate, tvHardWinRate;
    TextView tvAiSuggestion;
    TextView tvPlayerAnalysis;
    Button btnBack;

    ScoreManager scoreManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        // Initialize Views
        tvGamesPlayed = findViewById(R.id.tvGamesPlayed);
        tvWins = findViewById(R.id.tvWins);
        tvLosses = findViewById(R.id.tvLosses);
        tvTotalScore = findViewById(R.id.tvTotalScore);
        tvHighScore = findViewById(R.id.tvHighScore);
        btnBack = findViewById(R.id.btnBack);

        tvEasyStats = findViewById(R.id.tvEasyStats);
        tvMediumStats = findViewById(R.id.tvMediumStats);
        tvHardStats = findViewById(R.id.tvHardStats);
        tvEasyWinRate = findViewById(R.id.tvEasyWinRate);
        tvMediumWinRate = findViewById(R.id.tvMediumWinRate);
        tvHardWinRate = findViewById(R.id.tvHardWinRate);
        tvAiSuggestion = findViewById(R.id.tvAiSuggestion);
        tvPlayerAnalysis = findViewById(R.id.tvPlayerAnalysis);

        // Initialize ScoreManager
        scoreManager = new ScoreManager(this);

        // Display Statistics
        tvGamesPlayed.setText("Games Played : " + scoreManager.getGamesPlayed());
        tvWins.setText("Wins : " + scoreManager.getWins());
        tvLosses.setText("Losses : " + scoreManager.getLosses());
        tvTotalScore.setText("Total Score : " + scoreManager.getTotalScore());
        tvHighScore.setText("High Score : " + scoreManager.getHighScore());
        tvEasyStats.setText(
                "Easy : Games " + scoreManager.getEasyGames()
                        + " | Score " + scoreManager.getEasyScore()
        );

        tvMediumStats.setText(
                "Medium : Games " + scoreManager.getMediumGames()
                        + " | Score " + scoreManager.getMediumScore()
        );

        tvHardStats.setText(
                "Hard : Games " + scoreManager.getHardGames()
                        + " | Score " + scoreManager.getHardScore()
        );
        int easyGames = scoreManager.getEasyGames();
        int easyWins = scoreManager.getEasyWins();

        int mediumGames = scoreManager.getMediumGames();
        int mediumWins = scoreManager.getMediumWins();

        int hardGames = scoreManager.getHardGames();
        int hardWins = scoreManager.getHardWins();

        int easyWinRate = easyGames > 0
                ? (easyWins * 100) / easyGames
                : 0;

        int mediumWinRate = mediumGames > 0
                ? (mediumWins * 100) / mediumGames
                : 0;

        int hardWinRate = hardGames > 0
                ? (hardWins * 100) / hardGames
                : 0;

        tvEasyWinRate.setText("Easy Win Rate : " + easyWinRate + "%");
        tvMediumWinRate.setText("Medium Win Rate : " + mediumWinRate + "%");
        tvHardWinRate.setText("Hard Win Rate : " + hardWinRate + "%");

        DifficultySuggestionManager suggestionManager =
                new DifficultySuggestionManager();

        String suggestion = suggestionManager.getSuggestion(
                easyGames,
                easyWins,
                mediumGames,
                mediumWins,
                hardGames,
                hardWins
        );

        tvAiSuggestion.setText(suggestion);
        PlayerAnalyticsManager analyticsManager =
                new PlayerAnalyticsManager();

        String analysis = analyticsManager.generateAnalysis(
                scoreManager.getGamesPlayed(),
                scoreManager.getWins(),
                scoreManager.getLosses(),
                scoreManager.getTotalScore(),
                scoreManager.getHighScore(),
                easyGames,
                easyWins,
                mediumGames,
                mediumWins,
                hardGames,
                hardWins
        );

        tvPlayerAnalysis.setText(analysis);

        // Back Button
        btnBack.setOnClickListener(v -> finish());
    }
}