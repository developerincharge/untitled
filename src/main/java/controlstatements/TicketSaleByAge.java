package controlstatements;

import java.util.Scanner;
public class TicketSaleByAge {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter your age:");
        int age = scanner.nextInt();


        if (age < 13) {
            System.out.println("Child discount applies.");
        } else if (age <= 17) {
            System.out.println("Teen discount applies.");
        } else if (age < 65) {
            System.out.println("Standard price.");
        } else {
            System.out.println("Senior discount applies.");
        }


        // Get day selection from user
        System.out.println("Choose a day (1-7):");
        int day = scanner.nextInt();


        switch (day) {
            case 1 ->
                    System.out.println("You selected: Monday");
            case 2 ->
                    System.out.println("You selected: Tuesday");
            case 3 ->
                    System.out.println("You selected: Wednesday");
            case 4 ->
                    System.out.println("You selected: Thursday");
            case 5 ->
                    System.out.println("You selected: Friday");
            case 6 ->
                    System.out.println("You selected: Saturday");
            case 7 ->
                    System.out.println("You selected: Sunday");
            default ->
                    System.out.println("Invalid day number.");
        };

        scanner.close();

    }

}