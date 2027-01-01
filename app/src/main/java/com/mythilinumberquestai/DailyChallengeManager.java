package com.mythilinumberquestai;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DailyChallengeManager {

    private final SharedPreferences preferences;

    public DailyChallengeManager(Context context) {
        preferences = context.getSharedPreferences(
                "DailyChallenge",
                Context.MODE_PRIVATE
        );
    }

    public int getCurrentStreak() {

        String lastDate = preferences.getString("LastCompletedDate", "");

        if (lastDate.isEmpty()) {
            return 0;
        }

        if (isCompletedToday() || isYesterday(lastDate)) {
            return preferences.getInt("CurrentStreak", 0);
        }

        return 0;
    }
    public int getBestStreak() {
        return preferences.getInt("BestStreak", 0);
    }

    public boolean isCompletedToday() {
        String today = getTodayDate();

        return today.equals(
                preferences.getString("LastCompletedDate", "")
        );
    }

    public boolean completeDailyChallenge() {
        String today = getTodayDate();

        // Prevent duplicate completion and rewards today
        if (isCompletedToday()) {
            return false;
        }

        String lastDate = preferences.getString(
                "LastCompletedDate", ""
        );

        int currentStreak = getCurrentStreak();

        if (isYesterday(lastDate)) {
            currentStreak++;
        } else {
            currentStreak = 1;
        }

        int bestStreak = Math.max(
                currentStreak,
                getBestStreak()
        );

        preferences.edit()
                .putInt("CurrentStreak", currentStreak)
                .putInt("BestStreak", bestStreak)
                .putString("LastCompletedDate", today)
                .apply();

        return true;
    }

    public String getTodayDate() {
        return new SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
        ).format(new Date());
    }

    private boolean isYesterday(String date) {
        if (date == null || date.isEmpty()) {
            return false;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -1);

        String yesterday = new SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
        ).format(calendar.getTime());

        return yesterday.equals(date);
    }
}