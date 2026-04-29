package codeexamples;

import java.util.Scanner;

public class PalindromeRecursion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string to check if it's a palindrome: ");
        String str = input.next();
        System.out.println("Yes, "+ (isPalindrome(str)
                ? "the string is a palindrome."
                : "the string is not a palindrome."));
    }

       public static boolean isPalindrome(String str) {
              // Base case: if the string is empty or has only one character, it's a palindrome
              if (str.length() <= 1) {
                return true;
              }
              // Recursive case: check the first and last characters
              int lastPos = str.length() - 1;
              if (str.charAt(0) == str.charAt(lastPos)) {
                // If they match, check the substring excluding the first and last characters
                return isPalindrome(str.substring(1, lastPos));
              }
        return false;
       }
}

