package com.jadi.learntrack.util;

public class InputValidator {

    public static int parseInt(String input) {

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid number."
            );
        }
    }

    public static String requireNonEmpty(String input) {

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Input cannot be empty."
            );
        }

        return input.trim();
    }
}