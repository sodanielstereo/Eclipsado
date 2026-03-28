package com.example.utils;

/**
 * Validates the format of the secret word entered by the user.
 * The word must contain only letters from the Spanish alphabet,
 * have a length between 6 and 12 characters, and contain no spaces.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class FormatValidator {

    private static final String VALID_PATTERN = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ]{6,12}$";

    /**
     * Checks whether the secret word is valid according to the project rules.
     *
     * @param word secret word entered by the user
     * @return true if the word is valid, false otherwise
     */
    public static boolean isValidSecretWord(String word) {
        if (word == null) {
            return false;
        }

        String cleanWord = word.trim();

        if (!cleanWord.equals(word)) {
            return false;
        }

        return cleanWord.matches(VALID_PATTERN);
    }
}