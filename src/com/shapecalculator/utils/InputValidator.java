package com.shapecalculator.utils;

/**
 * Utility class for validating user input and dimensions.
 * Ensures data integrity and prevents invalid calculations.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public final class InputValidator {

    /** Private constructor to prevent instantiation */
    private InputValidator() {}

    /**
     * Validates if a dimension value is within acceptable range.
     *
     * @param value the dimension value to validate
     * @return true if the value is valid, false otherwise
     */
    public static boolean isValidDimension(double value) {
        return value >= Constants.MIN_DIMENSION &&
                value <= Constants.MAX_DIMENSION &&
                !Double.isNaN(value) &&
                !Double.isInfinite(value);
    }

    /**
     * Validates if a string can be parsed as a positive number.
     *
     * @param input the string input to validate
     * @return true if the input is a valid positive number, false otherwise
     */
    public static boolean isValidNumericInput(String input) {
        try {
            double value = Double.parseDouble(input.trim());
            return isValidDimension(value);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Formats a double value to specified decimal precision.
     *
     * @param value the value to format
     * @return formatted string representation of the value
     */
    public static String formatDecimal(double value) {
        return String.format("%." + Constants.DECIMAL_PRECISION + "f", value);
    }
}
