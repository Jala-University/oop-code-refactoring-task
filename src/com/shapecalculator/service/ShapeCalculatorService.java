package com.shapecalculator.service;

import com.shapecalculator.model.*;
import com.shapecalculator.utils.InputValidator;
import java.util.Scanner;

/**
 * Service class responsible for creating shapes based on user input.
 * Handles input validation and shape instantiation.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class ShapeCalculatorService {

    private final Scanner scanner;

    /**
     * Creates a new ShapeCalculatorService.
     *
     * @param scanner the scanner for user input
     */
    public ShapeCalculatorService(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Creates a Rectangle based on user input.
     *
     * @return a new Rectangle instance
     */
    public Rectangle createRectangle() {
        double width = getValidDimensionInput("Enter width: ");
        double height = getValidDimensionInput("Enter height: ");
        return new Rectangle(width, height);
    }

    /**
     * Creates a Circle based on user input.
     *
     * @return a new Circle instance
     */
    public Circle createCircle() {
        double radius = getValidDimensionInput("Enter radius: ");
        return new Circle(radius);
    }

    /**
     * Creates a Triangle based on user input.
     *
     * @return a new Triangle instance
     */
    public Triangle createTriangle() {
        System.out.println("Enter the three sides of the triangle:");
        double sideA = getValidDimensionInput("Enter side A: ");
        double sideB = getValidDimensionInput("Enter side B: ");
        double sideC = getValidDimensionInput("Enter side C: ");
        return new Triangle(sideA, sideB, sideC);
    }

    /**
     * Creates a Square based on user input.
     *
     * @return a new Square instance
     */
    public Square createSquare() {
        double side = getValidDimensionInput("Enter side length: ");
        return new Square(side);
    }

    /**
     * Creates a Sphere based on user input.
     *
     * @return a new Sphere instance
     */
    public Sphere createSphere() {
        double radius = getValidDimensionInput("Enter radius: ");
        return new Sphere(radius);
    }

    /**
     * Creates a Cube based on user input.
     *
     * @return a new Cube instance
     */
    public Cube createCube() {
        double side = getValidDimensionInput("Enter side length: ");
        return new Cube(side);
    }

    /**
     * Gets a valid dimension input from the user.
     * Continues prompting until a valid input is provided.
     *
     * @param prompt the prompt message to display
     * @return a valid dimension value
     */
    private double getValidDimensionInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            if (InputValidator.isValidNumericInput(input)) {
                return Double.parseDouble(input);
            } else {
                System.out.println("Invalid input. Please enter a positive number.");
            }
        }
    }
}
