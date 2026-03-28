package com.example.utils;

/**
 * Adapter implementation that compares letters by normalizing accents.
 * This allows accented and non-accented vowels to be treated as equal.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class AccentMatcherAdapter implements LetterMatcher {

    /**
     * Compares two letters after normalizing accented vowels.
     *
     * @param expected expected letter
     * @param input entered letter
     * @return true if both letters are equivalent after normalization
     */
    @Override
    public boolean matches(String expected, String input) {
        String normalizedExpected = AccentUtils.normalize(expected);
        String normalizedInput = AccentUtils.normalize(input);

        return normalizedExpected.equals(normalizedInput);
    }
}