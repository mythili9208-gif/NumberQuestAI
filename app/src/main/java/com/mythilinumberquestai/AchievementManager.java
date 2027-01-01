package com.mythilinumberquestai;

import android.content.Context;
import android.content.SharedPreferences;

public class AchievementManager {

    private SharedPreferences preferences;

    private static final String PREF_NAME = "NumberQuestAchievements";
    private static final String FIRST_VICTORY = "FirstVictory";
    private static final String SCORE_MASTER = "ScoreMaster";
    private static final String HARD_CHALLENGER = "HardChallenger";

    public AchievementManager(Context context) {

        preferences = context.getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    public void unlockFirstVictory() {

        preferences.edit()
                .putBoolean(FIRST_VICTORY, true)
                .apply();
    }
    public void unlockScoreMaster() {

        preferences.edit()
                .putBoolean(SCORE_MASTER, true)
                .apply();
    }
    public void unlockHardChallenger() {

        preferences.edit()
                .putBoolean(HARD_CHALLENGER, true)
                .apply();
    }

    public boolean isFirstVictoryUnlocked() {

        return preferences.getBoolean(FIRST_VICTORY, false);
    }
    public boolean isScoreMasterUnlocked() {

        return preferences.getBoolean(SCORE_MASTER, false);
    }
    public boolean isHardChallengerUnlocked() {

        return preferences.getBoolean(HARD_CHALLENGER, false);
    }
}