import java.util.Scanner;

/**
 * Simple Calculator Program
 * Supports basic arithmetic operations: +, -, *, /, %, ^
 */
public class Calculator {

    /**
     * Add two numbers
     */
    public static double add(double x, double y) {
        return x + y;
    }

    /**
     * Subtract two numbers
     */
    public static double subtract(double x, double y) {
        return x - y;
    }

    /**
     * Multiply two numbers
     */
    public static double multiply(double x, double y) {
        return x * y;
    }

    /**
     * Divide two numbers
     */
    public static double divide(double x, double y) {
        if (y == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return x / y;
    }

    /**
     * Get remainder of division
     */
    public static double modulo(double x, double y) {
        if (y == 0) {
            throw new ArithmeticException("Cannot take modulo with zero");
        }
        return x % y;
    }

    /**
     * Raise x to power y
     */
    public static double power(double x, double y) {
        return Math.pow(x, y);
    }

    /**
     * Perform calculation based on operator
     */
    public static double calculate(double num1, String operator, double num2) {
        switch (operator) {
            case "+":
                return add(num1, num2);
            case "-":
                return subtract(num1, num2);
            case "*":
                return multiply(num1, num2);
            case "/":
                return divide(num1, num2);
            case "%":
                return modulo(num1, num2);
            case "^":
                return power(num1, num2);
            default:
                throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    /**
     * Main calculator loop
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(40));
        System.out.println("         SIMPLE CALCULATOR");
        System.out.println("=".repeat(40));
        System.out.println("Operations: + - * / % ^");
        System.out.println("Type 'exit' to quit");
        System.out.println("=".repeat(40) + "\n");

        while (true) {
            try {
                System.out.print("Enter expression (e.g., 10 + 5): ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Thank you for using the calculator!");
                    break;
                }

                // Parse input
                String[] parts = input.split(" ");

                if (parts.length < 3) {
                    System.out.println("Invalid input. Format: number operator number\n");
                    continue;
                }

                try {
                    double num1 = Double.parseDouble(parts[0]);
                    String operator = parts[1];
                    double num2 = Double.parseDouble(parts[2]);

                    double result = calculate(num1, operator, num2);
                    System.out.printf("Result: %.2f %s %.2f = %.2f\n\n", num1, operator, num2, result);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter valid numbers.\n");
                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage() + "\n");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Valid operators: + - * / % ^\n");
                }

            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage() + "\n");
            }
        }

        scanner.close();
    }
}
