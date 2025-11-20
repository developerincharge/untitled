package controlstatements;

import java.util.Scanner;

public class SwitchExample {
    public static void main(String[] args) {
        /*
        switch(expression){
          case value1:  statement1;
          break;
          case value2:  statement2;
          break;
          // you can have any number of case statements.
          default:      statement3;
        } */


          System.out.println("Choose an Option: ");

           Scanner scanner = new Scanner(System.in);
//
//        int choice = scanner.nextInt();
//
//        switch(choice){
//            case 1:
//                System.out.println("Hello");
//                break;
//            case 2:
//                System.out.println("GoodBye");
//                break;
//            case 3:
//                System.out.println("Silence");
//                break;
//            default:
//                System.out.println("Invalid Choice");
//        }
//        System.out.println("Thank for using the program");
//

     int day = scanner.nextInt();

     switch(day){
         case 1:
             System.out.println("First day is Monday");
             break;
         case 2:
             System.out.println("Second day is Tuesday");
             break;
         case 3:
             System.out.println("Third day is Wednesday");
             break;
         case 4:
             System.out.println("Fourth day is Thursday");
             break;
         case 5:
             System.out.println("Fifth day is Friday");
             break;
         case 6:
             System.out.println("Sixth day is Saturday");
             break;
         case 7:
             System.out.println("Seventh day is Sunday");
             break;
         default:
             System.out.println("Invalid Day");
     }
        System.out.println("Thank for using the program");
    }
}
