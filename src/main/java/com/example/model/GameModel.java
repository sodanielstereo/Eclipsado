package com.example.model;

import com.example.utils.AccentMatcherAdapter;
import com.example.utils.LetterMatcher;

/**
 * Main model of the "Sol Eclipsado" game.
 * It stores the secret word, tracks revealed letters,
 * counts errors, manages help usage and determines
 * whether the player has won or lost.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class GameModel {

    public static final int MAX_ERRORS = 5;
    public static final int MAX_HELPS = 3;

    private final String secretWord;
    private final boolean[] revealedLetters;
    private final LetterMatcher letterMatcher;

    private int errors;
    private int helpsUsed;

    /**
     * Creates the game model with a valid secret word.
     *
     * @param secretWord secret word used in the game
     */
    public GameModel(String secretWord) {
        this.secretWord = secretWord.toLowerCase();
        this.revealedLetters = new boolean[secretWord.length()];
        this.errors = 0;
        this.helpsUsed = 0;
        this.letterMatcher = new AccentMatcherAdapter();
    }

    /**
     * Returns the secret word.
     *
     * @return secret word
     */
    public String getSecretWord() {
        return secretWord;
    }

    /**
     * Returns the length of the secret word.
     *
     * @return number of letters
     */
    public int getWordLength() {
        return secretWord.length();
    }

    /**
     * Returns the number of accumulated errors.
     *
     * @return number of errors
     */
    public int getErrors() {
        return errors;
    }

    /**
     * Returns the number of help usages already consumed.
     *
     * @return used helps
     */
    public int getHelpsUsed() {
        return helpsUsed;
    }

    /**
     * Returns the number of remaining helps.
     *
     * @return available helps
     */
    public int getRemainingHelps() {
        return MAX_HELPS - helpsUsed;
    }

    /**
     * Indicates whether a letter position has already been revealed.
     *
     * @param index position of the letter
     * @return true if the position is already revealed
     */
    public boolean isRevealed(int index) {
        return revealedLetters[index];
    }

    /**
     * Returns the letter at the requested position.
     *
     * @param index position inside the word
     * @return letter stored at that position
     */
    public char getLetterAt(int index) {
        return secretWord.charAt(index);
    }

    /**
     * Validates a user-entered letter for a specific position.
     * If the letter is incorrect, the error counter is increased.
     *
     * @param index target position
     * @param input entered letter
     * @return true if the letter is correct
     */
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
        boolean correct = letterMatcher.matches(expected, input);

        if (correct) {
            revealedLetters[index] = true;
        } else {
            errors++;
        }

        return correct;
    }

    /**
     * Reveals one missing letter if help is still available.
     *
     * @return revealed index, or -1 if help cannot be used
     */
    public int useHelp() {
        if (isGameOver() || helpsUsed >= MAX_HELPS) {
            return -1;
        }

        // Finds the first unrevealed letter and reveals it automatically.
        for (int i = 0; i < revealedLetters.length; i++) {
            if (!revealedLetters[i]) {
                revealedLetters[i] = true;
                helpsUsed++;
                return i;
            }
        }

        return -1;
    }

    /**
     * Checks whether the player has revealed the full word.
     *
     * @return true if the game has been won
     */
    public boolean isGameWon() {
        // If any letter remains hidden, the game is not won yet.
        for (boolean revealed : revealedLetters) {
            if (!revealed) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether the player reached the maximum number of errors.
     *
     * @return true if the game has been lost
     */
    public boolean isGameLost() {
        return errors >= MAX_ERRORS;
    }

    /**
     * Checks whether the game is already over.
     *
     * @return true if the player has won or lost
     */
    public boolean isGameOver() {
        return isGameWon() || isGameLost();
    }

    /**
     * Returns the visible sun progress.
     * A value of 1.0 means fully visible and 0.0 means fully eclipsed.
     *
     * @return remaining visible sun ratio
     */
    public double getSunProgress() {
        return Math.max(0, 1.0 - (errors * 0.2));
    }
}