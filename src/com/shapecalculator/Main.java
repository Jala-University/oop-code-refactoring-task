package com.shapecalculator;

import com.shapecalculator.controller.ShapeCalculatorController;

/**
 * Main class that serves as the entry point for the Shape Calculator application.
 * This application allows users to calculate the area and perimeter of various geometric shapes
 * including rectangles, circles, triangles, squares, spheres, and cubes.
 *
 * @author Shape Calculator Team
 * @version 1.0
 * @since 2025
 */
public class Main {

    /**
     * Main method that starts the Shape Calculator application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        ShapeCalculatorController controller = new ShapeCalculatorController();
        controller.start();
    }
}