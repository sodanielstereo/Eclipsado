package com.example.utils;

/**
 * Utility class used to normalize accented vowels.
 * It allows the game to treat accented and non-accented vowels
 * as equivalent characters during letter validation.
 *
 * @author Daniel Vallejo
 * @author Kevin Muñoz
 */
public class AccentUtils {

    /**
     * Normalizes a text by replacing accented vowels with their plain version.
     *
     * @param text input text
     * @return normalized text without accented vowels
     */
    public static String normalize(String text) {
        if (text == null) {
            return "";
        }

        return text.toLowerCase()
                .replace("á", "a")
                .replace("é", "e")
                .replace("í", "i")
                .replace("ó", "o")
                .replace("ú", "u");
    }
}