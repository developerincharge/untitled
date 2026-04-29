package codeexamples;

import java.util.Scanner;

public class PalindromeNumber {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to check if it is a palindrome:");
        int num = input.nextInt();
        boolean isPalindrome = isPalindrome(num);
        if (isPalindrome) {
            System.out.println(num + " is a palindrome.");
        } else {
            System.out.println(num + " is not a palindrome.");
        }
    }

    public static boolean isPalindrome(int num) {
        return num == reverse(num);
    }

     public static int reverse(int num) {
         int newNum = 0;
         while (num > 0) {
             int digit = num % 10; // Get the last dig
             newNum = newNum * 10 + digit; // Shift left and add last digit
             num /= 10; // Remove last digit
         }
         return newNum;
     }
}
