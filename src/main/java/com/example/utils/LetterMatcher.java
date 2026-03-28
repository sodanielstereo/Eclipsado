package com.example.utils;

/**
 * Defines a contract for comparing letters according to game rules.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public interface LetterMatcher {

    /**
     * Determines whether the expected letter and the user input
     * should be considered equivalent.
     *
     * @param expected correct letter from the secret word
     * @param input user-entered letter
     * @return true if both letters match according to the game rules
     */
    boolean matches(String expected, String input);
}