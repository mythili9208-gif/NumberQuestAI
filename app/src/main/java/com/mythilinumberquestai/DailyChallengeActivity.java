package com.mythilinumberquestai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DailyChallengeActivity extends AppCompatActivity {

    TextView tvCurrentStreak;
    TextView tvBestStreak;
    TextView tvDailyStatus;

    Button btnStartChallenge;
    Button btnDailyBack;

    DailyChallengeManager dailyChallengeManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_challenge);

        dailyChallengeManager = new DailyChallengeManager(this);

        tvCurrentStreak = findViewById(R.id.tvCurrentStreak);
        tvBestStreak = findViewById(R.id.tvBestStreak);
        tvDailyStatus = findViewById(R.id.tvDailyStatus);

        btnStartChallenge = findViewById(R.id.btnStartChallenge);
        btnDailyBack = findViewById(R.id.btnDailyBack);

        btnStartChallenge.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DailyChallengeActivity.this,
                    GameActivity.class
            );

            intent.putExtra("LEVEL", "Medium");
            intent.putExtra("DAILY_CHALLENGE", true);

            startActivity(intent);
        });

        btnDailyBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();

        tvCurrentStreak.setText(
                "Current Streak: " +
                        dailyChallengeManager.getCurrentStreak() +
                        " Days"
        );

        tvBestStreak.setText(
                "Best Streak: " +
                        dailyChallengeManager.getBestStreak() +
                        " Days"
        );

        if (dailyChallengeManager.isCompletedToday()) {
            tvDailyStatus.setText("✅ Status: Completed");
            btnStartChallenge.setEnabled(false);
            btnStartChallenge.setText("COMPLETED TODAY");
        } else {
            tvDailyStatus.setText("📌 Status: Not Completed");
            btnStartChallenge.setEnabled(true);
            btnStartChallenge.setText("🔥 START CHALLENGE");
        }
    }
}
