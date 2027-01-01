package com.mythilinumberquestai;

public class PlayerAnalyticsManager {

    public String generateAnalysis(
            int gamesPlayed,
            int wins,
            int losses,
            int totalScore,
            int highScore,
            int easyGames,
            int easyWins,
            int mediumGames,
            int mediumWins,
            int hardGames,
            int hardWins) {

        if (gamesPlayed == 0) {
            return "📈 Player Analysis: Start playing to unlock personalized performance insights!";
        }

        double overallWinRate =
                (double) wins / gamesPlayed * 100;

        String bestDifficulty = "";
        String needsImprovement = "";

        double bestRate = -1;
        double lowestRate = 101;

        // Easy
        if (easyGames > 0) {

            double easyRate =
                    (double) easyWins / easyGames * 100;

            if (easyRate > bestRate) {
                bestRate = easyRate;
                bestDifficulty = "Easy";
            }

            if (easyRate < lowestRate) {
                lowestRate = easyRate;
                needsImprovement = "Easy";
            }
        }

        // Medium
        if (mediumGames > 0) {

            double mediumRate =
                    (double) mediumWins / mediumGames * 100;

            if (mediumRate > bestRate) {
                bestRate = mediumRate;
                bestDifficulty = "Medium";
            }

            if (mediumRate < lowestRate) {
                lowestRate = mediumRate;
                needsImprovement = "Medium";
            }
        }

        // Hard
        if (hardGames > 0) {

            double hardRate =
                    (double) hardWins / hardGames * 100;

            if (hardRate > bestRate) {
                bestRate = hardRate;
                bestDifficulty = "Hard";
            }

            if (hardRate < lowestRate) {
                lowestRate = hardRate;
                needsImprovement = "Hard";
            }
        }

        if (overallWinRate >= 70) {

            return "📈 Player Analysis: Excellent performance! "
                    + "You perform best on " + bestDifficulty
                    + ". Keep challenging yourself!";

        } else if (overallWinRate >= 40) {

            return "📈 Player Analysis: Good progress! "
                    + "Your best difficulty is " + bestDifficulty
                    + ". Keep practicing " + needsImprovement
                    + " to improve your performance.";

        } else {

            return "📈 Player Analysis: Keep practicing! "
                    + "You currently perform best on " + bestDifficulty
                    + ". Focus on improving your "
                    + needsImprovement + " performance.";
        }
    }
}