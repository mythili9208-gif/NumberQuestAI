package com.mythilinumberquestai;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AchievementsActivity extends AppCompatActivity {

    TextView tvFirstVictoryIcon;
    TextView tvScoreMasterIcon;
    TextView tvHardChallengerIcon;
    AchievementManager achievementManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievements);

        tvFirstVictoryIcon = findViewById(R.id.tvFirstVictoryIcon);
        tvScoreMasterIcon = findViewById(R.id.tvScoreMasterIcon);
        tvHardChallengerIcon = findViewById(R.id.tvHardChallengerIcon);

        achievementManager = new AchievementManager(this);

        if (achievementManager.isFirstVictoryUnlocked()) {
            tvFirstVictoryIcon.setText("🔓");
        } else {
            tvFirstVictoryIcon.setText("🔒");
        }

        if (achievementManager.isScoreMasterUnlocked()) {
            tvScoreMasterIcon.setText("🔓");
        } else {
            tvScoreMasterIcon.setText("🔒");
        }

        if (achievementManager.isHardChallengerUnlocked()) {
            tvHardChallengerIcon.setText("🔓");
        } else {
            tvHardChallengerIcon.setText("🔒");
        }
    }
}