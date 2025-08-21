package com.shapecalculator.controller;

import com.shapecalculator.model.Shape;
import com.shapecalculator.service.ShapeCalculatorService;
import com.shapecalculator.utils.Constants;
import com.shapecalculator.utils.InputValidator;
import java.util.Scanner;

/**
 * Controller class that manages user interaction and application flow.
 * Handles menu display, user input processing, and result presentation.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class ShapeCalculatorController {

    private final Scanner scanner;
    private final ShapeCalculatorService service;

    /**
     * Creates a new ShapeCalculatorController.
     */
    public ShapeCalculatorController() {
        this.scanner = new Scanner(System.in);
        this.service = new ShapeCalculatorService(scanner);
    }

    /**
     * Starts the shape calculator application.
     * Displays the main menu and processes user selections.
     */
    public void start() {
        printWelcomeMessage();

        int option = 0;
        while (option != Constants.EXIT_OPTION) {
            displayMenu();
            option = getValidMenuOption();

            if (option != Constants.EXIT_OPTION) {
                processMenuOption(option);
                promptContinue();
            }
        }

        printGoodbyeMessage();
        scanner.close();
    }

    /**
     * Prints the welcome message.
     */
    private void printWelcomeMessage() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        SHAPE CALCULATOR v1.0        ║");
        System.out.println("║     Calculate Area & Perimeter      ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Displays the main menu options.
     */
    private void displayMenu() {
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│            SHAPE OPTIONS            │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ 1. Rectangle                        │");
        System.out.println("│ 2. Circle                           │");
        System.out.println("│ 3. Triangle                         │");
        System.out.println("│ 4. Square                           │");
        System.out.println("│ 5. Sphere (3D)                      │");
        System.out.println("│ 6. Cube (3D)                        │");
        System.out.println("│ 7. Exit                             │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Choose an option (1-7): ");
    }

    /**
     * Gets a valid menu option from the user.
     *
     * @return a valid menu option number
     */
    private int getValidMenuOption() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int option = Integer.parseInt(input);

                if (option >= 1 && option <= Constants.EXIT_OPTION) {
                    return option;
                } else {
                    System.out.print("Invalid option. Please choose 1-7: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number (1-7): ");
            }
        }
    }

    /**
     * Processes the selected menu option and creates the corresponding shape.
     *
     * @param option the selected menu option
     */
    private void processMenuOption(int option) {
        try {
            Shape shape = createShapeFromOption(option);
            displayResults(shape);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.out.println("Please try again with valid inputs.");
        }
    }

    /**
     * Creates a shape based on the menu option selected.
     *
     * @param option the selected menu option
     * @return the created shape
     * @throws IllegalArgumentException if option is invalid
     */
    private Shape createShapeFromOption(int option) {
        System.out.println();

        switch (option) {
            case 1: return service.createRectangle();
            case 2: return service.createCircle();
            case 3: return service.createTriangle();
            case 4: return service.createSquare();
            case 5: return service.createSphere();
            case 6: return service.createCube();
            default: throw new IllegalArgumentException("Invalid menu option: " + option);
        }
    }

    /**
     * Displays the calculation results for a shape.
     *
     * @param shape the shape to display results for
     */
    private void displayResults(Shape shape) {
        System.out.println();
        System.out.println("┌─────────────────────────────────────┐");
        System.out.println("│              RESULTS                │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│ Shape: " + String.format("%-27s", shape.getName()) + " │");
        System.out.println("│ Area: " + String.format("%-28s",
                InputValidator.formatDecimal(shape.calculateArea())) + " │");

        String perimeterLabel = (shape.getName().equals("Sphere") || shape.getName().equals("Cube"))
                ? "Circumference/Edge" : "Perimeter";
        System.out.println("│ " + perimeterLabel + ": " + String.format("%-" + (31 - perimeterLabel.length()) + "s",
                InputValidator.formatDecimal(shape.calculatePerimeter())) + " │");
        System.out.println("└─────────────────────────────────────┘");
    }

    /**
     * Prompts the user to continue or return to menu.
     */
    private void promptContinue() {
        System.out.println();
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
        System.out.println();
    }

    /**
     * Prints the goodbye message.
     */
    private void printGoodbyeMessage() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     Thank you for using Shape       ║");
        System.out.println("║         Calculator v1.0!            ║");
        System.out.println("╚══════════════════════════════════════╝");
    }
}
