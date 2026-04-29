package coding;

import java.util.Scanner;

public class SumOfDigits {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        int sum = sumOfDigits(number);
        System.out.println("Sum of Digits is: " + sum);
        input.close();

    }

    public static int sumOfDigits(int num){
        int sum = 0;
        while(num > 0){
            sum = sum+ (num % 10);
            num /= 10;
        }
        return sum;
    }
}
