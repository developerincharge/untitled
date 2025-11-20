package loops;

import java.util.Random;
import java.util.Scanner;

public class InfiniteLoopNumberGuessing {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random  = new Random();
        int secretNumber = random.nextInt(100);
        int userGuess;
        System.out.println("Welcome to the number guessing game");
        while(true) {
            System.out.println("######################################");
            System.out.println("Guess a number between 0 and 99 :\n");
            userGuess = scanner.nextInt();

            if(userGuess == secretNumber) {
                System.out.println("Congratulations!!! You found the secret number!");
                break;

            } else if(userGuess < secretNumber) {
                System.out.println("Your guess is too low! try again !!");

            }else {
                System.out.println("Your guess is too high! try again !!");
            }

            System.out.println("#############");
            System.out.println("Guess again!");


        }
        System.out.println( " user Guess : "+userGuess +"  secretNumber  : "+ secretNumber);
    }
}
