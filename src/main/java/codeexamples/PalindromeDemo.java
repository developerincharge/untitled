package codeexamples;

import java.io.BufferedReader;
import java.io.InputStreamReader;


public class PalindromeDemo {
    public static void main(String[] args) {
        System.out.println("Enter the number of elements:");
        int[] arr;

        try (var br = new BufferedReader(new InputStreamReader(System.in))) {
            // Read the number of elements
            var number = Integer.parseInt(br.readLine());
            arr = new int[number];

            System.out.println("Enter the elements:");
            for (int i = 0; i < number; i++) {
                try {
                    arr[i] = Integer.parseInt(br.readLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input, please enter an integer.");
                    i--; // Retry the current index
                }
            }
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
            return;
        }

        // Check if the array is a palindrome
        if (isPalindrome(arr)) {
            System.out.println("The array is a Palindrome.");
        } else {
            System.out.println("The array is Not a Palindrome.");
        }
    }

    private static boolean isPalindrome(int[] arr) {
        var length = arr.length;
        for (int i = 0; i < length / 2; i++) {
            if (arr[i] != arr[length - i - 1]) {
                return false;
            }
        }
        return true;
    }
}

