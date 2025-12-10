package controlstatements;

import java.util.Scanner;

public class SwitchExpressions1 {
    public static void main(String[] args) {
        /*
         * Switch expressions are a new feature in Java 14.
         * switch(value){
         * case "option1" -> " You have selected option 1";
         * case "option2" -> " You have selected option 2";
         * default -> " You have selected an invalid option";
         * };
         */

        System.out.println("Choose an Option: ");
        Scanner scanner = new Scanner(System.in);

        int choice = scanner.nextInt();
        System.out.println(menuOptions(choice));
        System.out.println("Thank for using the program");
       scanner.close();

//
//        int day = scanner.nextInt();
//        String dayOfWeek = switch(day){
//            case 1, 2, 3, 4, 5 -> "Weekday";
//            case 6, 7 -> "Weekend";
//            default -> "Invalid Day";
//        };
//        System.out.println(dayOfWeek);
//        System.out.println("Thank for using the program");


    }

    private static String menuOptions(int choice) {

/*        return switch(choice){
            case 1, 5, 6 ->  "Hello";
            case 2 ->  "GoodBye";
            case 3 ->  "Silence";
            case 4 ->  {
                int sum = 2 + 2;
                yield "The sum of 2 + 2 = "+sum;
            }
            default -> "Invalid Choice";
        };*/

        //  char choice;
        return switch(choice){
        case 1 -> "a";
        case 2 -> "e";
        case 3 -> "i";
        case 4 -> "o";
        case 5 -> "u";
            default -> "Invalid Choice";

        };
    }
}
