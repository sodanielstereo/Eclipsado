package com.example.utils;

public class FormatValidator {

    private static final String VALID_PATTERN = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ]{6,12}$";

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