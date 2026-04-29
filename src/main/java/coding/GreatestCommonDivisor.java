package coding;

import java.util.Scanner;

public class GreatestCommonDivisor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number:");
        int first = input.nextInt();
        System.out.print("Enter the second number:");
        int second = input.nextInt();

        int gcd = findGCD(first, second);
        System.out.println("The greatest common divisor of " + first + " and " + second + " is: " + gcd);
    }

       public static int findGCD(int num1, int num2) {
           int gcd = 1 ;
              int i = 2;
              int least = least(num1, num2);
              while(i <= least){
                  if(num1 % i == 0 && num2 % i == 0){
                      gcd = i;
                  }
                  i++;
              }
        return gcd;
    }

    public static int least(int num1, int num2) {
        int least = 1;
        if (num1 < num2) {
            least = num1;
        } else {
            least = num2;
        }
        return least;
    }
}
