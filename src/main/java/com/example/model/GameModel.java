package com.example.model;

import com.example.utils.AccentUtils;

public class GameModel {

    public static final int MAX_ERRORS = 5;
    public static final int MAX_HELPS = 3;

    private final String secretWord;
    private final boolean[] revealedLetters;
    private int errors;
    private int helpsUsed;

    public GameModel(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
        this.revealedLetters = new boolean[secretWord.length()];
        this.errors = 0;
        this.helpsUsed = 0;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public int getWordLength() {
        return secretWord.length();
    }

    public int getErrors() {
        return errors;
    }

    public int getHelpsUsed() {
        return helpsUsed;
    }

    public int getRemainingHelps() {
        return MAX_HELPS - helpsUsed;
    }

    public boolean isRevealed(int index) {
        return revealedLetters[index];
    }

    public char getLetterAt(int index) {
        return secretWord.charAt(index);
    }

    public boolean tryLetter(int index, String input) {
        if (isGameOver()) {
            return false;
        }

        if (input == null || input.isBlank()) {
            return false;
        }

        if (revealedLetters[index]) {
            return true;
        }

        String expected = String.valueOf(secretWord.charAt(index));
        String normalizedInput = AccentUtils.normalize(input);
        String normalizedExpected = AccentUtils.normalize(expected);

        boolean correct = normalizedInput.equals(normalizedExpected);

        if (correct) {
            revealedLetters[index] = true;
        } else {
            errors++;
        }

        return correct;
    }

    public int useHelp() {
        if (isGameOver() || helpsUsed >= MAX_HELPS) {
            return -1;
        }

        for (int i = 0; i < revealedLetters.length; i++) {
            if (!revealedLetters[i]) {
                revealedLetters[i] = true;
                helpsUsed++;
                return i;
            }
        }

        return -1;
    }

    public boolean isGameWon() {
        for (boolean revealed : revealedLetters) {
            if (!revealed) {
                return false;
            }
        }
        return true;
    }

    public boolean isGameLost() {
        return errors >= MAX_ERRORS;
    }

    public boolean isGameOver() {
        return isGameWon() || isGameLost();
    }

    public double getSunProgress() {
        return Math.max(0, 1.0 - (errors * 0.2));
    }
}