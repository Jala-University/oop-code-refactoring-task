package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Cube (3D shape) with equal sides.
 * Calculates surface area and perimeter of one face.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Cube extends Shape {

    private final double side;

    /**
     * Creates a new Cube with specified side length.
     *
     * @param side the length of the cube's side
     * @throws IllegalArgumentException if side length is invalid
     */
    public Cube(double side) {
        super("Cube");
        this.side = side;
        validateDimensions();
    }

    /**
     * Calculates the surface area of the cube.
     * Formula: 6s² (6 faces)
     *
     * @return the surface area
     */
    @Override
    public double calculateArea() {
        return 6 * side * side;
    }

    /**
     * Calculates the perimeter of one face of the cube.
     * Formula: 4s
     *
     * @return the perimeter of one face
     */
    @Override
    public double calculatePerimeter() {
        return 4 * side;
    }

    @Override
    protected void validateDimensions() {
        if (!InputValidator.isValidDimension(side)) {
            throw new IllegalArgumentException("Invalid side: " + side);
        }
    }

    public double getSide() { return side; }

    @Override
    public String toString() {
        return String.format("%s (side: %.2f)", getName(), side);
    }
}