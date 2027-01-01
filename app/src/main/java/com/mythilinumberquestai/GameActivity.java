package com.mythilinumberquestai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.os.CountDownTimer;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;
import com.mythilinumberquestai.ScoreManager;

public class GameActivity extends AppCompatActivity {

    TextView tvInstruction, tvResult, tvScore;
    EditText etGuess;
    Button btnGuess;
    TextView tvTimer;
    Button btnHint;

    CountDownTimer countDownTimer;
    SoundManager soundManager;
    AchievementManager achievementManager;
    AIHintManager aiHintManager;

    Random random = new Random();
    ScoreManager scoreManager;
    int secretNumber;
    int score = 0;
    int chances = 10;
    int lastGuess = -1;
    int lowerBound = 1;
    int upperBound;

    String level;
    int maxNumber;
    boolean isDailyChallenge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        scoreManager = new ScoreManager(this);
        soundManager = new SoundManager(this);
        achievementManager = new AchievementManager(this);
        aiHintManager = new AIHintManager();

        tvInstruction = findViewById(R.id.tvInstruction);
        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);
        etGuess = findViewById(R.id.etGuess);
        btnGuess = findViewById(R.id.btnGuess);
        tvTimer = findViewById(R.id.tvTimer);
        btnHint = findViewById(R.id.btnHint);


        level = getIntent().getStringExtra("LEVEL");

        if (level == null) {
            level = "Medium";
        }
        isDailyChallenge = getIntent().getBooleanExtra("DAILY_CHALLENGE", false);

        switch (level) {
            case "Easy":
                maxNumber = 50;
                break;

            case "Hard":
                maxNumber = 200;
                break;

            default:
                maxNumber = 100;
                break;
        }
        upperBound = maxNumber;

        secretNumber = random.nextInt(maxNumber) + 1;

        tvInstruction.setText(
                "Difficulty : " + level +
                        "\nGuess a number between 1 and " + maxNumber +
                        "\nChances Left : " + chances);

        tvScore.setText("Score : 0");
        countDownTimer = new CountDownTimer(60000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

                tvTimer.setText("⏰ Time Left : " + (millisUntilFinished / 1000));

            }

            @Override
            public void onFinish() {
                countDownTimer = null;
                tvTimer.setText("⏰ Time's Up!");
                soundManager.playTimeoutSound();
                scoreManager.incrementGamesPlayed();
                scoreManager.incrementLosses();
                scoreManager.saveDifficultyScore(level, 0);

                Intent intent = new Intent(GameActivity.this, ResultActivity.class);
                intent.putExtra("RESULT", "⏰ Time's Up!");
                intent.putExtra("SCORE", 0);
                intent.putExtra("LEVEL", level);
                intent.putExtra("DAILY_CHALLENGE", isDailyChallenge);

                startActivity(intent);
                finish();
            }
        }.start();

        btnHint.setOnClickListener(v -> {

            String hint = aiHintManager.generateHint(
                    secretNumber,
                    maxNumber,
                    lowerBound,
                    upperBound,
                    lastGuess
            );

            tvResult.setText(hint);

        });

        btnGuess.setOnClickListener(v -> {
            String input = etGuess.getText().toString().trim();

            if (input.isEmpty()) {
                tvResult.setText("Please enter a number");
                return;
            }

            int guess = Integer.parseInt(input);
            lastGuess = guess;

            if (guess == secretNumber) {
                score = chances * 10;
                achievementManager.unlockFirstVictory();
                if (scoreManager.getTotalScore() + score >= 100) {
                    achievementManager.unlockScoreMaster();
                }
                if (level.equals("Hard")) {
                    achievementManager.unlockHardChallenger();
                }
                stopTimer();
                soundManager.playWinSound();
                Intent intent = new Intent(GameActivity.this, ResultActivity.class);
                intent.putExtra("RESULT", "🎉 You Win!");
                intent.putExtra("SCORE", score);
                intent.putExtra("LEVEL", level);
                intent.putExtra("DAILY_CHALLENGE", isDailyChallenge);
                scoreManager.incrementGamesPlayed();
                scoreManager.incrementWins();
                scoreManager.saveDifficultyScore(level, score);
                startActivity(intent);
                finish();

            } else {

                chances--;

                if (guess < secretNumber) {

                    lowerBound = guess + 1;

                    tvResult.setText("📉 Too Low! Try a Higher Number.");

                } else {

                    upperBound = guess - 1;

                    tvResult.setText("📈 Too High! Try a Lower Number.");
                }

                tvInstruction.setText(
                        "Difficulty : " + level +
                                "\nGuess a number between 1 and " + maxNumber +
                                "\nChances Left : " + chances);

                if (chances == 0) {
                    stopTimer();
                    soundManager.playLoseSound();
                    Intent intent = new Intent(GameActivity.this, ResultActivity.class);
                    intent.putExtra("RESULT", "❌ Game Over!");
                    intent.putExtra("SCORE", score);
                    intent.putExtra("LEVEL", level);
                    intent.putExtra("DAILY_CHALLENGE", isDailyChallenge);
                    scoreManager.incrementGamesPlayed();
                    scoreManager.incrementLosses();
                    scoreManager.saveDifficultyScore(level, score);
                    startActivity(intent);
                    finish();
                }
            }

            etGuess.setText("");
        });
    }
    private void stopTimer() {

        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }

    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTimer();

    }
}