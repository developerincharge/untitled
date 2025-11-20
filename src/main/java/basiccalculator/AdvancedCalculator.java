package basiccalculator;

import java.util.Scanner;

public class AdvancedCalculator {
    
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
        if (b == 0) return "Error: Division by zero";
        return a / b;
    }
    
    public static Object calculate(double a, double b, String operation) {
        switch (operation) {
            case "+": return add(a, b);
            case "-": return subtract(a, b);
            case "*": return multiply(a, b);
            case "/": return divide(a, b);
            default: return "Invalid operation: " + operation;
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Advanced Java Calculator ===");
        
        // Get initial numbers
        System.out.print("Enter first number: ");
        double currentResult = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        
        boolean continueCalculating = true;
        
        while (continueCalculating) {
            // Get operation
            System.out.print("Enter operation (+, -, *, /) or 'q' to quit: ");
            String operation = scanner.nextLine().trim();
            
            if (operation.equalsIgnoreCase("q")) {
                continueCalculating = false;
                break;
            }
            
            // Get next number
            System.out.print("Enter next number: ");
            double nextNumber = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            
            // Perform calculation
            Object result = calculate(currentResult, nextNumber, operation);
            
            if (result instanceof String) {
                System.out.println("Error: " + result);
                break;
            } else {
                System.out.printf("%.2f %s %.2f = %.2f%n", 
                    currentResult, operation, nextNumber, (Double) result);
                currentResult = (Double) result;
            }
        }
        
        System.out.println("Final result: " + currentResult);
        scanner.close();
    }
}