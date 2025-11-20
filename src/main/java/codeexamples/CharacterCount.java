package codeexamples;

import java.util.HashMap;
import java.util.Map;

public class CharacterCount {
    public static void main(String[] args) {
        String input = "aabbbbccddeedfaaccc";
        Map<Character, Integer> charCount = getCharacterCount(input);
        
        // Print the results
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            System.out.println("Character '" + entry.getKey() + "' appears " + entry.getValue() + " times");
        }
    }
    
    public static Map<Character, Integer> getCharacterCount(String str) {
        Map<Character, Integer> countMap = new HashMap<>();
        
        for (char c : str.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        
        return countMap;
    }
}