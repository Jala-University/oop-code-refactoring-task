# Shape Calculator

A clean, object-oriented Java application for calculating the area and perimeter of various geometric shapes.

[![MIT License](https://img.shields.io/badge/License-MIT-green.svg)](https://choosealicense.com/licenses/mit/)
[![Java](https://img.shields.io/badge/Java-11+-blue.svg)](https://www.oracle.com/java/)
[![Code Quality](https://img.shields.io/badge/Code%20Quality-Clean%20Code-brightgreen.svg)](#clean-code-principles)

## 🚀 Features

- **Multiple Shape Support**: Rectangle, Circle, Triangle, Square, Sphere (3D), and Cube (3D)
- **Accurate Calculations**: Mathematically correct formulas with proper validation
- **Input Validation**: Comprehensive error handling and user-friendly input validation
- **Clean Architecture**: Well-organized code following OOP principles and clean code standards
- **Interactive CLI**: Beautiful command-line interface with formatted output
- **Extensible Design**: Easy to add new shapes and functionality

## 📁 Project Structure

```
src/
├── com/shapecalculator/
│   ├── Main.java                           # Application entry point
│   ├── controller/
│   │   └── ShapeCalculatorController.java  # User interaction controller
│   ├── model/
│   │   ├── Shape.java                      # Abstract base class
│   │   ├── Rectangle.java                  # Rectangle implementation
│   │   ├── Circle.java                     # Circle implementation
│   │   ├── Triangle.java                   # Triangle implementation
│   │   ├── Square.java                     # Square implementation
│   │   ├── Sphere.java                     # Sphere implementation
│   │   └── Cube.java                       # Cube implementation
│   ├── service/
│   │   └── ShapeCalculatorService.java     # Shape creation service
│   └── utils/
│       ├── InputValidator.java             # Input validation utilities
│       └── Constants.java                  # Application constants
├── out/                                    # Compiled classes (generated)
├── README.md                               # This file
└── LICENSE                                 # MIT License
```

## 🛠️ Installation & Setup

### Prerequisites

- Java 11 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code, etc.) or command line

### Running the Application

#### Using Command Line:

1. **Clone or download the project**
2. **Navigate to the project directory**
3. **Create the output directory:**
   ```bash
   mkdir out
   ```
4. **Compile the Java files:**
   ```bash
   javac -d out src/com/shapecalculator/utils/Constants.java src/com/shapecalculator/utils/InputValidator.java src/com/shapecalculator/model/Shape.java src/com/shapecalculator/model/*.java src/com/shapecalculator/service/ShapeCalculatorService.java src/com/shapecalculator/controller/ShapeCalculatorController.java src/com/shapecalculator/Main.java
   ```
5. **Run the application:**
   ```bash
   java -cp out com.shapecalculator.Main
   ```

#### Using an IDE:

1. **Import the project** into your IDE
2. **Set the source folder** to `src`
3. **Run the `Main.java` class**

## 🎯 Usage

When you run the application, you'll see an interactive menu:

```
╔══════════════════════════════════════╗
║        SHAPE CALCULATOR v1.0        ║
║     Calculate Area & Perimeter      ║
╚══════════════════════════════════════╝

┌─────────────────────────────────────┐
│            SHAPE OPTIONS            │
├─────────────────────────────────────┤
│ 1. Rectangle                        │
│ 2. Circle                           │
│ 3. Triangle                         │
│ 4. Square                           │
│ 5. Sphere (3D)                      │
│ 6. Cube (3D)                        │
│ 7. Exit                             │
└─────────────────────────────────────┘
```

### Shape-Specific Inputs

- **Rectangle**: Width and Height
- **Circle**: Radius
- **Triangle**: Three sides (validates triangle inequality)
- **Square**: Side length
- **Sphere**: Radius (calculates surface area and great circle circumference)
- **Cube**: Side length (calculates surface area and face perimeter)

### Example Output

```
┌─────────────────────────────────────┐
│              RESULTS                │
├─────────────────────────────────────┤
│ Shape: Circle                       │
│ Area: 78.54                         │
│ Perimeter: 31.42                    │
└─────────────────────────────────────┘
```

## 🧮 Mathematical Formulas

| Shape | Area Formula | Perimeter Formula |
|-------|-------------|-------------------|
| **Rectangle** | `width × height` | `2 × (width + height)` |
| **Circle** | `π × r²` | `2 × π × r` |
| **Triangle** | `√(s × (s-a) × (s-b) × (s-c))` * | `a + b + c` |
| **Square** | `side²` | `4 × side` |
| **Sphere** | `4 × π × r²` | `2 × π × r` ** |
| **Cube** | `6 × side²` | `4 × side` *** |

\* *s = semi-perimeter, using Heron's formula*  
\** *Great circle circumference*  
\*** *Perimeter of one face*

## 🏗️ Architecture & Design Patterns

### Clean Code Principles Applied

- **Single Responsibility**: Each class has one clear purpose
- **Open/Closed**: Easy to extend with new shapes without modifying existing code
- **Dependency Inversion**: High-level modules don't depend on low-level modules
- **DRY (Don't Repeat Yourself)**: Common functionality abstracted into base classes and utilities
- **Meaningful Names**: Self-documenting code with descriptive variable and method names
- **Small Functions**: Methods are focused and do one thing well
- **Error Handling**: Comprehensive input validation and exception handling

### Design Patterns Used

- **Template Method Pattern**: `Shape` abstract class defines the structure
- **Factory Pattern**: `ShapeCalculatorService` creates shape instances
- **MVC Pattern**: Clear separation of Model, View (CLI), and Controller
- **Strategy Pattern**: Each shape implements its own calculation strategy

### Package Organization

- `model/`: Domain entities (shapes)
- `controller/`: User interaction logic
- `service/`: Business logic and shape creation
- `utils/`: Utility classes and constants

## 🔧 Key Improvements from Original Code

### Fixed Mathematical Errors

- **Rectangle perimeter**: Was `2 * a * b`, now correctly `2 * (a + b)`
- **Circle area**: Was `4 * π * r²`, now correctly `π * r²`
- **Triangle calculations**: Now uses proper Heron's formula with triangle inequality validation
- **Sphere area**: Now correctly calculates surface area
- **Cube calculations**: Fixed to properly calculate surface area (6 faces)

### Enhanced Architecture

- **Proper OOP design** with inheritance and polymorphism
- **Input validation** prevents crashes and invalid calculations
- **Error handling** with meaningful error messages
- **Package organization** for better maintainability
- **Constants management** for configuration values
- **Service layer** for business logic separation

### Improved User Experience

- **Beautiful CLI interface** with formatted output
- **Input validation** with helpful error messages
- **Clear prompts** and instructions
- **Formatted results** with proper decimal precision
- **Continue prompts** for better flow control

## 🧪 Testing

While unit tests are not included in this version, the code is designed to be easily testable:

- **Pure functions** with no side effects
- **Dependency injection** through constructor parameters
- **Validation methods** can be tested independently
- **Each shape calculation** can be unit tested

### Suggested Test Cases

```java
// Example test structure
@Test
public void testRectangleArea() {
    Rectangle rectangle = new Rectangle(5.0, 3.0);
    assertEquals(15.0, rectangle.calculateArea(), 0.001);
}

@Test
public void testInvalidDimensions() {
    assertThrows(IllegalArgumentException.class, () -> {
        new Rectangle(-1, 5);
    });
}
```

## 🚀 Future Enhancements

- **Unit Testing**: Comprehensive test suite with JUnit
- **GUI Interface**: JavaFX or Swing-based graphical interface
- **More Shapes**: Ellipse, Pentagon, Hexagon, Trapezoid, etc.
- **3D Shapes**: Cylinder, Cone, Pyramid, etc.
- **File I/O**: Save/load calculations from files
- **Calculation History**: Keep track of previous calculations
- **Unit Conversions**: Support for different measurement units
- **Area/Perimeter Comparisons**: Compare multiple shapes
- **Batch Processing**: Calculate multiple shapes at once

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-shape`)
3. Follow the existing code style and patterns
4. Add appropriate documentation and comments
5. Commit your changes (`git commit -am 'Add new shape: Pentagon'`)
6. Push to the branch (`git push origin feature/new-shape`)
7. Create a Pull Request

### Code Style Guidelines

- Use meaningful variable and method names
- Follow Java naming conventions (camelCase, PascalCase)
- Add JavaDoc comments for public methods and classes
- Validate all inputs and handle edge cases
- Keep methods small and focused
- Use constants instead of magic numbers
- Follow the existing package structure

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.


## 👥 Authors

- **Shape Calculator Team - Diego Alejandro Botina** - Initial work and refactoring

## 🙏 Acknowledgments

- Original codebase provided inspiration for this clean code refactoring
- Java community for best practices and design patterns
- Clean Code principles by Robert C. Martin
- Object-Oriented Design patterns

---

**Made with ❤️ and clean code principles**