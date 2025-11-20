package codeexamples;

public class PalindromeChecker {

    // Reverses a string by building new string character by character
    public static String reverseWord(String word) {
        return new StringBuilder(word).reverse().toString();
    }

    // Checks if word reads same forwards and backwards
    public static boolean isPalindrome(String word) {
        return word.equals(reverseWord(word));
    }

    // Verifies if all strings in array are palindromes
    public static boolean checkAllPalindromes(String[] arr) {
        for (String word : arr) {
            if (!isPalindrome(word)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String[] words1 = {"madam", "racecar", "level"};
        String[] words2 = {"hello", "world", "python"};
        
        System.out.println(checkAllPalindromes(words1)); // true
        System.out.println(checkAllPalindromes(words2)); // false
    }
}