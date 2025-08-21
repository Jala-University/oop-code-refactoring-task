package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Square shape with equal sides.
 * Extends Rectangle with equal width and height.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Square extends Rectangle {

    /**
     * Creates a new Square with specified side length.
     *
     * @param side the length of the square's side
     * @throws IllegalArgumentException if side length is invalid
     */
    public Square(double side) {
        super(side, side);
    }

    /**
     * Gets the side length of the square.
     *
     * @return the side length
     */
    public double getSide() {
        return getWidth();
    }

    @Override
    public String toString() {
        return String.format("Square (side: %.2f)", getSide());
    }
}