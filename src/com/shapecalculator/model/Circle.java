package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Circle shape with radius dimension.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Circle extends Shape {

    private final double radius;

    /**
     * Creates a new Circle with specified radius.
     *
     * @param radius the radius of the circle
     * @throws IllegalArgumentException if radius is invalid
     */
    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
        validateDimensions();
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    protected void validateDimensions() {
        if (!InputValidator.isValidDimension(radius)) {
            throw new IllegalArgumentException("Invalid radius: " + radius);
        }
    }

    public double getRadius() { return radius; }

    @Override
    public String toString() {
        return String.format("%s (radius: %.2f)", getName(), radius);
    }
}
