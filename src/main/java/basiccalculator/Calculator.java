package basiccalculator;

import java.util.Scanner;

public class Calculator {
    
    // Calculator operations
    public static double add(double a, double b) {
        return a + b;
    }
    
    public static double subtract(double a, double b) {
        return a - b;
    }
    
    public static double multiply(double a, double b) {
        return a * b;
    }
    
    public static Object divide(double a, double b) {
        if (b == 0) {
            return "Error: Division by zero";
        }
        return a / b;
    }
    
    // Main calculation method
    public static Object calculate(double a, double b, String operation) {
        switch (operation) {
            case "+":
                System.out.println("Addition : ");
                return add(a, b);
            case "-":
                System.out.println("Substraction : ");
                return subtract(a, b);
            case "*":
                System.out.println("Multiplication : ");
                return multiply(a, b);
            case "/":
                System.out.println("Division : ");
                return divide(a, b);
            default:
                return "Invalid Calculator operation";
        }
    }
    
    // Method to get valid double input
    public static double getNumberInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter a valid number.");
            }
        }
    }
    
    // Method to get valid operation input
    public static String getOperationInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equals("+") || input.equals("-") || input.equals("*") || input.equals("/")) {
                return input;
            }
            System.out.println("Invalid operation! Please enter +, -, *, or /");
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Java Calculator ===");
        
        // First calculation
        String operation = getOperationInput(scanner, "Pick operation (+, -, *, /): ");
        double n1 = getNumberInput(scanner, "Enter first number: ");
        double n2 = getNumberInput(scanner, "Enter second number: ");
        
        Object output = calculate(n1, n2, operation);
        System.out.printf("%.2f %s %.2f = %s%n", n1, operation, n2, output);
        
        // Second calculation (chaining) - only if first was successful
        if (output instanceof String) {
            System.out.println("Cannot chain operations due to: " + output);
        } else {
            System.out.print("Enter an operation (+, -, *, /) or 'q' to quit: ");
            String newOperation = scanner.nextLine().trim();

            if (!newOperation.equalsIgnoreCase("q")) {
                double n3 = getNumberInput(scanner, "Enter next number: ");
                Object finalOutput = calculate((Double) output, n3, newOperation);
                System.out.printf("%.2f %s %.2f = %s%n", (Double) output, newOperation, n3, finalOutput);

            }
        }
        scanner.close();
        System.out.println("Calculator closed. Thank you!");
    }
}