package controlstatements;

import java.util.Scanner;

public class SwitchExpressions {
    public static void main(String[] args) {
        System.out.println("=== Letter Type Checker ===");
        System.out.println("Enter a single letter: ");
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();
        
        if (input.isEmpty()) {
            System.out.println("No input provided.");
        } else if (input.length() > 1) {
            System.out.println("Please enter only ONE letter, not: " + input + ". Try again.");
        } else {
            char letter = input.charAt(0);
            String result = checkLetterType(letter);
            System.out.println("Result: " + result);
        }
        
        System.out.println("\nThanks for using the program!");
        scanner.close();
    }

    private static String checkLetterType(char letter) {
        // Check if input is a letter
        if (!Character.isLetter(letter)) {
            return "Error: '" + letter + "' is not a letter. Please enter A-Z or a-z.";
        }
        
        // Convert to lowercase for easier comparison
        char lowerLetter = Character.toLowerCase(letter);
        
        // Switch expression to determine vowel or consonant
        return switch(lowerLetter) {
            case 'a', 'e', 'i', 'o', 'u' -> 
                "The letter '" + letter + "' is a vowel.";
            default -> 
                "The letter '" + letter + "' is a consonant.";
        };
    }
    
    // Bonus: Alternative method using traditional switch statement
    private static String checkLetterTypeTraditional(char letter) {
        if (!Character.isLetter(letter)) {
            return "'" + letter + "' is not a letter.";
        }
        
        char lowerLetter = Character.toLowerCase(letter);
        
        switch(lowerLetter) {
            case 'a': case 'e': case 'i': case 'o': case 'u':
                return "'" + letter + "' is a vowel.";
            default:
                return "'" + letter + "' is a consonant.";
        }
    }
}