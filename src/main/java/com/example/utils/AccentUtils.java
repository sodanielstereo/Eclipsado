package com.example.utils;

public class AccentUtils {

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