package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Triangle shape with three sides.
 * Uses Heron's formula for area calculation.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Triangle extends Shape {

    private final double sideA;
    private final double sideB;
    private final double sideC;

    /**
     * Creates a new Triangle with three sides.
     *
     * @param sideA the length of side A
     * @param sideB the length of side B
     * @param sideC the length of side C
     * @throws IllegalArgumentException if any side is invalid or triangle inequality is violated
     */
    public Triangle(double sideA, double sideB, double sideC) {
        super("Triangle");
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        validateDimensions();
    }

    @Override
    public double calculateArea() {
        double semiPerimeter = calculatePerimeter() / 2.0;
        return Math.sqrt(semiPerimeter *
                (semiPerimeter - sideA) *
                (semiPerimeter - sideB) *
                (semiPerimeter - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    protected void validateDimensions() {
        if (!InputValidator.isValidDimension(sideA)) {
            throw new IllegalArgumentException("Invalid side A: " + sideA);
        }
        if (!InputValidator.isValidDimension(sideB)) {
            throw new IllegalArgumentException("Invalid side B: " + sideB);
        }
        if (!InputValidator.isValidDimension(sideC)) {
            throw new IllegalArgumentException("Invalid side C: " + sideC);
        }

        // Triangle inequality theorem validation
        if (sideA + sideB <= sideC || sideB + sideC <= sideA || sideA + sideC <= sideB) {
            throw new IllegalArgumentException("Triangle inequality violated: sides cannot form a valid triangle");
        }
    }

    public double getSideA() { return sideA; }
    public double getSideB() { return sideB; }
    public double getSideC() { return sideC; }

    @Override
    public String toString() {
        return String.format("%s (sides: %.2f, %.2f, %.2f)", getName(), sideA, sideB, sideC);
    }
}