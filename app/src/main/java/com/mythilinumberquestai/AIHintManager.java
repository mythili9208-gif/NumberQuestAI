package com.mythilinumberquestai;

import java.util.Random;

public class AIHintManager {

    private Random random = new Random();

    public String generateHint(
            int secretNumber,
            int maxNumber,
            int lowerBound,
            int upperBound,
            int lastGuess) {

        int rangeSize = upperBound - lowerBound;

        // If the player is very close, give a strong hint
        if (lastGuess != -1 && rangeSize <= 10) {

            return "🤖 AI Hint: You're very close! Try between "
                    + lowerBound + " and " + upperBound + ".";
        }

        // Randomly choose one of the available hints
        int hintType = random.nextInt(4);

        switch (hintType) {

            case 0:

                if (secretNumber % 2 == 0) {
                    return "🤖 AI Hint: The secret number is EVEN.";
                } else {
                    return "🤖 AI Hint: The secret number is ODD.";
                }

            case 1:

                int middle = maxNumber / 2;

                if (secretNumber <= middle) {
                    return "🤖 AI Hint: The number is in the LOWER half.";
                } else {
                    return "🤖 AI Hint: The number is in the UPPER half.";
                }

            case 2:

                if (secretNumber > maxNumber / 2) {
                    return "🤖 AI Hint: Try a number greater than "
                            + (maxNumber / 2) + ".";
                } else {
                    return "🤖 AI Hint: Try a number less than or equal to "
                            + (maxNumber / 2) + ".";
                }

            default:

                if (lastGuess != -1 && lowerBound < upperBound) {

                    return "🤖 AI Hint: The secret number is between "
                            + lowerBound + " and " + upperBound + ".";

                } else {

                    if (secretNumber % 2 == 0) {
                        return "🤖 AI Hint: The secret number is EVEN.";
                    } else {
                        return "🤖 AI Hint: The secret number is ODD.";
                    }
                }
        }
    }
}