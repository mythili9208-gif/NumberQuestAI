package com.mythilinumberquestai;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import android.content.Intent;

public class SettingsActivity extends AppCompatActivity {

    Switch switchDarkMode;
    Switch switchSound;
    SharedPreferences preferences;
    Button btnBack;
    Button btnResetStats;
    Button btnAchievements;
    Button btnStatistics;
    Button btnProfile;
    Button btnLeaderboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        preferences = getSharedPreferences("Settings", MODE_PRIVATE);

        boolean isDarkMode = preferences.getBoolean("DarkMode", false);
        boolean isSoundEnabled =
                preferences.getBoolean("SoundEnabled", true);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        }

        setContentView(R.layout.activity_settings);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchSound = findViewById(R.id.switchSound);
        btnBack = findViewById(R.id.btnBack);
        btnResetStats = findViewById(R.id.btnResetStats);
        btnAchievements = findViewById(R.id.btnAchievements);
        btnStatistics = findViewById(R.id.btnStatistics);
        btnProfile = findViewById(R.id.btnProfile);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);


        switchDarkMode.setChecked(isDarkMode);
        switchSound.setChecked(isSoundEnabled);

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {

            preferences.edit()
                    .putBoolean("DarkMode", isChecked)
                    .apply();

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );
            } else {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );
            }
        });
        switchSound.setOnCheckedChangeListener((buttonView, isChecked) -> {


            preferences.edit()
                    .putBoolean("SoundEnabled", isChecked)
                    .apply();


        });


        btnResetStats.setOnClickListener(v -> {

            new androidx.appcompat.app.AlertDialog.Builder(SettingsActivity.this)
                    .setTitle("Reset Statistics?")
                    .setMessage("This will clear all your game statistics. This action cannot be undone.")
                    .setNegativeButton("CANCEL", null)
                    .setPositiveButton("RESET", (dialog, which) -> {
                        // Reset logic will be added in the next step
                        ScoreManager scoreManager =
                                new ScoreManager(SettingsActivity.this);

                        scoreManager.resetStatistics();

                    })
                    .show();
        });
        btnAchievements.setOnClickListener(v -> {
            Intent intent = new Intent(SettingsActivity.this, AchievementsActivity.class);
            startActivity(intent);
        });
        btnStatistics.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SettingsActivity.this,
                    StatsActivity.class
            );

            startActivity(intent);
        });
        btnProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SettingsActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
        });

        btnLeaderboard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SettingsActivity.this,
                    LeaderboardActivity.class
            );

            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}

