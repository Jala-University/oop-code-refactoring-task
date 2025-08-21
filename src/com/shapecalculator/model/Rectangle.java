package com.shapecalculator.model;

import com.shapecalculator.utils.InputValidator;

/**
 * Represents a Rectangle shape with width and height dimensions.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Rectangle extends Shape {

    private final double width;
    private final double height;

    /**
     * Creates a new Rectangle with specified dimensions.
     *
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     * @throws IllegalArgumentException if any dimension is invalid
     */
    public Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
        validateDimensions();
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    protected void validateDimensions() {
        if (!InputValidator.isValidDimension(width)) {
            throw new IllegalArgumentException("Invalid width: " + width);
        }
        if (!InputValidator.isValidDimension(height)) {
            throw new IllegalArgumentException("Invalid height: " + height);
        }
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    @Override
    public String toString() {
        return String.format("%s (width: %.2f, height: %.2f)", getName(), width, height);
    }
}