package com.shapecalculator.utils;

/**
 * Mathematical and application constants used throughout the Shape Calculator.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public final class Constants {

    /** Private constructor to prevent instantiation */
    private Constants() {}

    /** Minimum valid dimension value */
    public static final double MIN_DIMENSION = 0.001;

    /** Maximum valid dimension value */
    public static final double MAX_DIMENSION = 1_000_000.0;

    /** Decimal precision for calculations */
    public static final int DECIMAL_PRECISION = 2;

    /** Application exit option */
    public static final int EXIT_OPTION = 7;
}