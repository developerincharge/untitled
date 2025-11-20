package coding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CountDuplicateCharacterAndFrequencies {
    public static void main(String[] args) {
        String s = "abcadghtabcghrt";
        findDuplicateCharacters(s);
    }

    public static void findDuplicateCharacters(String str) {
        // Create a HashMap to store character counts
        Map<Character, Integer> charCountMap = new HashMap<>();
        // Convert the string to a character array
        char[] chars = str.toCharArray();
        // Count the occurrence of each character
        for (char c : chars) {
            if (charCountMap.containsKey(c)) {
                charCountMap.put(c, charCountMap.get(c) + 1);
            } else {
                charCountMap.put(c, 1);
            }
        }

        // Print characters that appear more than once

        System.out.println(charCountMap);

        System.out.println("Duplicate characters:");
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " - " + entry.getValue() + " times");
            }
        }
    }

}
