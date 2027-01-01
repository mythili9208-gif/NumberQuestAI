package com.mythilinumberquestai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DifficultyActivity extends AppCompatActivity {

    Button btnEasy, btnMedium, btnHard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_difficulty);

        btnEasy = findViewById(R.id.btnEasy);
        btnMedium = findViewById(R.id.btnMedium);
        btnHard = findViewById(R.id.btnHard);

        btnEasy.setOnClickListener(v -> {
            openGame("Easy");
        });

        btnMedium.setOnClickListener(v -> {
            openGame("Medium");
        });

        btnHard.setOnClickListener(v -> {
            openGame("Hard");
        });
    }

    private void openGame(String level) {

        Intent intent = new Intent(DifficultyActivity.this, GameActivity.class);

        intent.putExtra("LEVEL", level);

        startActivity(intent);
    }
}