package com.mythilinumberquestai;

public class DifficultySuggestionManager {

    public String getSuggestion(
            int easyGames,
            int easyWins,
            int mediumGames,
            int mediumWins,
            int hardGames,
            int hardWins) {

        if (easyGames >= 3) {

            double easyWinRate = (double) easyWins / easyGames;

            if (easyWinRate >= 0.70) {
                return "🤖 AI Suggestion: You are doing great on Easy! Try Medium difficulty.";
            }
        }

        if (mediumGames >= 3) {

            double mediumWinRate = (double) mediumWins / mediumGames;

            if (mediumWinRate >= 0.70) {
                return "🤖 AI Suggestion: You are strong on Medium! Try Hard difficulty.";
            }

            if (mediumWinRate < 0.40) {
                return "🤖 AI Suggestion: Medium seems challenging. Keep practicing!";
            }
        }

        if (hardGames >= 3) {

            double hardWinRate = (double) hardWins / hardGames;

            if (hardWinRate >= 0.60) {
                return "🤖 AI Suggestion: Excellent Hard-mode performance!";
            }
        }

        return "🤖 AI Suggestion: Keep playing to unlock personalized difficulty advice!";
    }
}