package com.shapecalculator.model;

/**
 * Abstract base class representing a geometric shape.
 * Defines the contract for all shapes that can calculate area and perimeter.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public abstract class Shape {

    /** The name of the shape */
    protected final String name;

    /**
     * Constructor for Shape.
     *
     * @param name the name of the shape
     * @throws IllegalArgumentException if name is null or empty
     */
    protected Shape(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Shape name cannot be null or empty");
        }
        this.name = name.trim();
    }

    /**
     * Calculates the area of the shape.
     *
     * @return the area of the shape
     */
    public abstract double calculateArea();

    /**
     * Calculates the perimeter of the shape.
     *
     * @return the perimeter of the shape
     */
    public abstract double calculatePerimeter();

    /**
     * Gets the name of the shape.
     *
     * @return the name of the shape
     */
    public String getName() {
        return name;
    }

    /**
     * Validates the dimensions of the shape.
     *
     * @throws IllegalArgumentException if any dimension is invalid
     */
    protected abstract void validateDimensions();

    @Override
    public String toString() {
        return String.format("Shape: %s", name);
    }
}