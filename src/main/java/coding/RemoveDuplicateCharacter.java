package coding;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateCharacter {

    public static void main(String[] args) {
        String s = "abcadgtabcghrt";
        removeDuplicateCharacters(s);
        removeDuplicates(s);
    }
    private static void removeDuplicateCharacters(String str) {
        // Create a HashSet to store unique characters
        Set<Character> uniqueChars = new HashSet<>();
        // Use a StringBuilder to construct the result
        StringBuilder result = new StringBuilder();
        // Iterate through the string and add unique characters to the result
        for (char c : str.toCharArray()) {  // str.toCharArray() -> convert string to character array
            if (!uniqueChars.contains(c)) { // if character is not present in HashSet
                uniqueChars.add(c);      // add character to HashSet
                result.append(c);
            }
        }
        // Print the result
        System.out.println("String after removing duplicates: " + result);
    }

    public static void removeDuplicates(String str) {
        // Create a HashSet to store unique characters
        Set<Character> set = new HashSet<>();
        // Use a StringBuffer to construct the result
        StringBuffer sb = new StringBuffer();
        // Iterate through the string and add unique characters to the String Buffer
        for (int i = 0; i < str.length(); i++) {
            Character c = str.charAt(i);
            if (!set.contains(c)) {
                set.add(c);
                sb.append(c);
            }
        }
        // Print the result
        System.out.println("String after removing duplicates: " + sb);
        }

}
