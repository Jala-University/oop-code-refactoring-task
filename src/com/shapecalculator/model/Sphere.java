package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Sphere (3D shape) with radius dimension.
 * Calculates surface area and circumference of great circle.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Sphere extends Shape {

    private final double radius;

    /**
     * Creates a new Sphere with specified radius.
     *
     * @param radius the radius of the sphere
     * @throws IllegalArgumentException if radius is invalid
     */
    public Sphere(double radius) {
        super("Sphere");
        this.radius = radius;
        validateDimensions();
    }

    /**
     * Calculates the surface area of the sphere.
     * Formula: 4πr²
     *
     * @return the surface area
     */
    @Override
    public double calculateArea() {
        return 4 * Math.PI * radius * radius;
    }

    /**
     * Calculates the circumference of the sphere's great circle.
     * Formula: 2πr
     *
     * @return the circumference
     */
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