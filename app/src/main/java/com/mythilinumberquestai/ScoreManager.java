package com.mythilinumberquestai;

import android.content.Context;
import android.content.SharedPreferences;

public class ScoreManager {

    private SharedPreferences preferences;

    private static final String PREF_NAME = "NumberQuestScore";
    private static final String TOTAL_SCORE = "TotalScore";
    private static final String HIGH_SCORE = "HighScore";
    private static final String GAMES_PLAYED = "gamesPlayed";
    private static final String WINS = "wins";
    private static final String LOSSES = "losses";
    private static final String EASY_GAMES = "easyGames";
    private static final String EASY_SCORE = "easyScore";

    private static final String MEDIUM_GAMES = "mediumGames";
    private static final String MEDIUM_SCORE = "mediumScore";

    private static final String HARD_GAMES = "hardGames";
    private static final String HARD_SCORE = "hardScore";
    private static final String EASY_WINS = "easyWins";
    private static final String MEDIUM_WINS = "mediumWins";
    private static final String HARD_WINS = "hardWins";
    public ScoreManager(Context context) {

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );

    }


    // Save current game score
    public void saveScore(int score) {

        int totalScore = getTotalScore() + score;

        int highScore = getHighScore();

        if (score > highScore) {
            highScore = score;
        }


        preferences.edit()
                .putInt(TOTAL_SCORE, totalScore)
                .putInt(HIGH_SCORE, highScore)
                .apply();

    }
    public void saveDifficultyScore(String level, int score) {

        String gamesKey;
        String scoreKey;

        switch (level) {

            case "Easy":
                gamesKey = EASY_GAMES;
                scoreKey = EASY_SCORE;
                break;

            case "Hard":
                gamesKey = HARD_GAMES;
                scoreKey = HARD_SCORE;
                break;

            default:
                gamesKey = MEDIUM_GAMES;
                scoreKey = MEDIUM_SCORE;
                break;
        }

        int gamesPlayed = preferences.getInt(gamesKey, 0);
        int totalScore = preferences.getInt(scoreKey, 0);

        preferences.edit()
                .putInt(gamesKey, gamesPlayed + 1)
                .putInt(scoreKey, totalScore + score)
                .apply();
    }
    public int getEasyGames() {

        return preferences.getInt(EASY_GAMES, 0);

    }

    public int getEasyScore() {

        return preferences.getInt(EASY_SCORE, 0);

    }

    public int getMediumGames() {

        return preferences.getInt(MEDIUM_GAMES, 0);

    }

    public int getMediumScore() {

        return preferences.getInt(MEDIUM_SCORE, 0);

    }

    public int getHardGames() {

        return preferences.getInt(HARD_GAMES, 0);

    }

    public int getHardScore() {

        return preferences.getInt(HARD_SCORE, 0);

    }
    public int getEasyWins() {

        return preferences.getInt(EASY_WINS, 0);

    }

    public int getMediumWins() {

        return preferences.getInt(MEDIUM_WINS, 0);

    }

    public int getHardWins() {

        return preferences.getInt(HARD_WINS, 0);

    }
    public void saveDifficultyWin(String level) {

        String winsKey;

        switch (level) {

            case "Easy":
                winsKey = EASY_WINS;
                break;

            case "Hard":
                winsKey = HARD_WINS;
                break;

            default:
                winsKey = MEDIUM_WINS;
                break;
        }

        int wins = preferences.getInt(winsKey, 0);

        preferences.edit()
                .putInt(winsKey, wins + 1)
                .apply();
    }


    // Get total score
    public int getTotalScore() {

        return preferences.getInt(TOTAL_SCORE, 0);

    }


    // Get highest score
    public int getHighScore() {

        return preferences.getInt(HIGH_SCORE, 0);

        }
    public void incrementGamesPlayed() {

        int gamesPlayed = preferences.getInt(GAMES_PLAYED, 0);

        preferences.edit()
                .putInt(GAMES_PLAYED, gamesPlayed + 1)
                .apply();

    }
    public int getGamesPlayed() {

        return preferences.getInt(GAMES_PLAYED, 0);

    }
    public void incrementWins() {

        int wins = preferences.getInt(WINS, 0);

        preferences.edit()
                .putInt(WINS, wins + 1)
                .apply();

    }
    public void incrementLosses() {

        int losses = preferences.getInt(LOSSES, 0);

        preferences.edit()
                .putInt(LOSSES, losses + 1)
                .apply();

    }
    public int getWins() {

        return preferences.getInt(WINS, 0);

    }

    public int getLosses() {

        return preferences.getInt(LOSSES, 0);

    }

    public void resetStatistics() {

        preferences.edit()
                .clear()
                .apply();

    }
    public void saveDailyBonus(int bonus) {

        int totalScore = getTotalScore() + bonus;

        preferences.edit()
                .putInt(TOTAL_SCORE, totalScore)
                .apply();
    }

}

