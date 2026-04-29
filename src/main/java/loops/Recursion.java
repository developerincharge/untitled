package loops;

import java.util.Scanner;

public class Recursion {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to calculate its factorial: ");
        int number = input.nextInt();
        long result1 = factorialIterative1(number);
        System.out.println("Factorial of " + number + " is: " + result1);
        long result2 =  factorialIterative2(number);
        System.out.println("Factorial of " + number + " is: " + result2);
        long result3 = factorialRecursive(number);
        System.out.println("Factorial of " + number + " is: " + result3);
    }

    public static long factorialIterative1(int number) {
        System.out.println("Function called with number: " + number);
        if (number < 2) {
            return 1;
        }

        return number * factorialIterative1(number - 1);
    }
    public static long factorialIterative2(int number) {

        long result = 1;
      for(int i = 1; i <= number; i++){
          System.out.println("Function called with number: " + result);
            result *= i;
      }
        return result;
    }

    public static long factorialRecursive(int number) {
        System.out.println("Function called with number: " + number);
        if (number == 1 || number == 0) {
            return 1;
        }
        return number * factorialRecursive(number - 1);
    }
}
