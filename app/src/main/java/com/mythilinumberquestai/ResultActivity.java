package com.mythilinumberquestai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult, tvScore, tvLevel;
    Button btnPlayAgain, btnHome;
    Button btnBackToDaily;
    TextView tvTotalScore, tvHighScore;
    ScoreManager scoreManager;
    DailyChallengeManager dailyChallengeManager;
    boolean isDailyChallenge;
    TextView tvPerformance;
    Button btnStatistics;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);
        tvLevel = findViewById(R.id.tvLevel);

        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnHome = findViewById(R.id.btnHome);
        tvTotalScore = findViewById(R.id.tvTotalScore);
        tvHighScore = findViewById(R.id.tvHighScore);
        tvPerformance = findViewById(R.id.tvPerformance);
        btnStatistics = findViewById(R.id.btnStatistics);
        btnBackToDaily = findViewById(R.id.btnBackToDaily);

        scoreManager = new ScoreManager(this);
        dailyChallengeManager = new DailyChallengeManager(this);

        Intent intent = getIntent();

        String result = intent.getStringExtra("RESULT");
        boolean isWin = result != null && result.contains("Win");
        int score = intent.getIntExtra("SCORE", 0);
        String level = intent.getStringExtra("LEVEL");
        isDailyChallenge = intent.getBooleanExtra("DAILY_CHALLENGE", false);

        if (isDailyChallenge) {
            btnBackToDaily.setVisibility(View.VISIBLE);

            btnPlayAgain.setVisibility(View.GONE);
            btnHome.setVisibility(View.GONE);
            btnStatistics.setVisibility(View.GONE);
        }

        if (isDailyChallenge && result != null && result.contains("Win")) {

            boolean completed = dailyChallengeManager.completeDailyChallenge();

            if (completed) {
                scoreManager.saveDailyBonus(20);

                result = "🎉 DAILY CHALLENGE COMPLETED!";
            } else {
                result = "🎉 DAILY CHALLENGE ALREADY COMPLETED!";
            }
        }

        if (result != null) {

            tvResult.setText(result);
            if (isWin && level != null) {
                scoreManager.saveDifficultyWin(level);
            }

            Animation animation;

            if (result.contains("Win")) {

                animation = AnimationUtils.loadAnimation(
                        this,
                        R.anim.win_animation
                );

            } else {

                animation = AnimationUtils.loadAnimation(
                        this,
                        R.anim.lose_animation
                );
            }
            if (isWin) {
                animation = AnimationUtils.loadAnimation(
                        this,
                        R.anim.win_animation
                );
            } else {
                animation = AnimationUtils.loadAnimation(
                        this,
                        R.anim.lose_animation
                );
            }

            tvResult.startAnimation(animation);
        }

        tvScore.setText("Score : " + score);
        scoreManager.saveScore(score);

        tvTotalScore.setText(
                "Total Score : " + scoreManager.getTotalScore()
        );

        tvHighScore.setText(
                "High Score : " + scoreManager.getHighScore()
        );

        if (level != null) {
            tvLevel.setText("Difficulty : " + level);
        }
        if (score >= 90) {

            tvPerformance.setText("🎯 Amazing! Perfect Guess!");

        } else if (score >= 50) {

            tvPerformance.setText("🔥 Great Job! Keep Playing!");

        } else {

            tvPerformance.setText("💪 Good Try! Improve Next Time!");

        }

        btnPlayAgain.setOnClickListener(v -> {

            Intent playIntent = new Intent(ResultActivity.this, DifficultyActivity.class);
            startActivity(playIntent);
            finish();

        });


        btnHome.setOnClickListener(v -> {

            Intent homeIntent = new Intent(ResultActivity.this, MainActivity.class);
            startActivity(homeIntent);
            finish();

        });

        btnStatistics.setOnClickListener(v -> {

            Intent statsIntent = new Intent(ResultActivity.this, StatsActivity.class);
            startActivity(statsIntent);

        });

        btnBackToDaily.setOnClickListener(v -> {
            finish();
        });
    }
}