package coding;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountOfEachCharacter {

    public static void main(String[] args) {
        String s = "abcadghtabcghrt";


        System.out.println("First method to count each character in a string");

        countCharacterFrequency(s);
        System.out.println();
       // store the value in Map
        Map<Character, Integer> map = new HashMap<>();

        // convert to charArray
        char[] chars = s.toCharArray();
        // storing each character in the map with the enhanced Forloop
        for (char ch : chars){
            // check if the key is already present
            if(!map.containsKey(ch)){

                map.put(ch, 1);
            }else{
                map.compute(ch, (k, cnt) -> cnt + 1);
            }

        }
        System.out.println("Second method to count each character in a string");
        System.out.println("Count Frequencies of each Character  :");
        System.out.println(map);

        findDuplicateCharacters(s);
    }

    public static void countCharacterFrequency(String str) {
        // Create a HashMap to store character frequencies
        Map<Character, Integer> frequencyMap = new HashMap<>();
        // Convert the string to a character array
        char[] chars = str.toCharArray();
        // Count the frequency of each character
        for (char c : chars) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }

        System.out.println("First method to count each character in a string");

        // Print the frequency of each character
        System.out.println("Count Frequencies of each Character  :");
        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            System.out.print("  " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();

    }

        public static void findDuplicateCharacters(String str) {
            // Create a HashMap to store character counts
            Map<Character, Integer> charCountMap = new HashMap<>();
            // Convert the string to a character array
            char[] chars1 = str.toCharArray();
            // Count the occurrence of each character
            for (char c : chars1) {
                if (charCountMap.containsKey(c)) {
                    charCountMap.put(c, charCountMap.get(c) + 1);
                } else {
                    charCountMap.put(c, 1);
                }
            }
            System.out.println(charCountMap);
    }
}
