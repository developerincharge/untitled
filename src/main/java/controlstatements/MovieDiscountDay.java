package controlstatements;

import java.util.Scanner;

public class MovieDiscountDay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get age from user
        System.out.println("Enter your age:");
        int age = scanner.nextInt();
        
        // Apply discount logic based on age
        String discountMessage;
        
        if (age < 13) {
            discountMessage = "Child discount applies.";
        } else if (age >= 13 && age <= 17) {
            discountMessage = "Teen discount applies.";
        } else if (age >= 18 && age <= 64) {
            discountMessage = "Standard price.";
        } else {
            discountMessage = "Senior discount applies.";
        }
        // Get day selection from user
        System.out.println("Choose a day (1-7):");
        int dayNumber = scanner.nextInt();
        
        // Use switch statement to print day name
        String dayName;
        
        switch (dayNumber) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day number.";
                break;
        }
        System.out.println(discountMessage);
        System.out.println("You selected: " + dayName);
        
        scanner.close();
    }
}