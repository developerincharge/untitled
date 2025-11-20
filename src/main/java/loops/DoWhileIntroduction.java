package loops;

import java.util.Scanner;

public class DoWhileIntroduction {
    public static void main(String[] args) {

        /*
        do{
            // code to be executed
        }while(condition);
        */

        // this works as well
//        int i = 0;
//        do{
//            System.out.println("Hello");
//            i++;
//        }while(i < 10);


        // infinite loop , it will never stop

        /*
        do{
            System.out.println("Hello");
        }while(true);
         */


        // ATM example

        System.out.println("Welcome to ATM");
        Scanner scanner = new Scanner(System.in);
        String continueTransaction;

        do{
            System.out.println("Please select an option");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("Enter your option : \n");
            int choice = scanner.nextInt();
              scanner.nextLine();
            switch (choice){
                case 1 -> System.out.println("Balance: $1000");

                case 2 -> System.out.println("Deposit Money Successfully");

                case 3 -> System.out.println("Withdraw Money Successfully");

                case 4 -> System.out.println("Thank you for using our ATM");

                default -> System.out.println("Invalid option");
            }
            System.out.println("Do you want to do more transactions? (Yes / No)");
            continueTransaction = scanner.nextLine();
        } while(continueTransaction.equalsIgnoreCase("yes"));
        System.out.println("Thank You for using our ATM. Have a nice day");

    }
}
