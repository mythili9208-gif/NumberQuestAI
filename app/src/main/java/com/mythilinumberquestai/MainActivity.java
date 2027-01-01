package com.mythilinumberquestai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    Button playButton;
    Button settingsButton;
    Button exitButton;
    Button dailyChallengeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences preferences =
                getSharedPreferences("Settings", MODE_PRIVATE);

        boolean isDarkMode =
                preferences.getBoolean("DarkMode", false);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        }


        setContentView(R.layout.activity_main);

        playButton = findViewById(R.id.playButton);
        settingsButton = findViewById(R.id.settingsButton);
        exitButton = findViewById(R.id.exitButton);
        dailyChallengeButton = findViewById(R.id.dailyChallengeButton);

        playButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DifficultyActivity.class);
            startActivity(intent);
        });

        dailyChallengeButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DailyChallengeActivity.class);
            startActivity(intent);
        });

        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        exitButton.setOnClickListener(v -> {

            new androidx.appcompat.app.AlertDialog.Builder(MainActivity.this)
                    .setTitle("Exit Game?")
                    .setMessage("Are you sure you want to exit NumberQuestAI?")
                    .setNegativeButton("NO", null)
                    .setPositiveButton("YES", (dialog, which) -> {
                        finishAffinity();
                    })
                    .show();
        });


    }
}