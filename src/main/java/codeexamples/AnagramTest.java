package codeexamples;

import java.util.HashMap;
import java.util.Map;

public class AnagramTest {

    public static boolean anagramChecker(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // Count character frequencies
        Map<Character, Integer> charCountMap1 = getCharCountMap(str1);
        Map<Character, Integer> charCountMap2 = getCharCountMap(str2);

     return  charCountMap1.equals(charCountMap2);

      }

    private static Map<Character, Integer> getCharCountMap(String str) {

    Map<Character, Integer> map = new HashMap<>();
    for(char c : str.toCharArray()) {
        map.put(c, map.getOrDefault(c, 0) + 1);
    }
    return map;

    }
    public static void main(String[] args) {

//        String word1 = "Triangle";
//        String word2 = "integral";

        String word1 = "silent";
        String word2 = "listen";



        boolean isAnagram = anagramChecker(word1, word2);

        System.out.println("Are the words \"" + word1 + "\" and \"" + word2 + "\" anagrams? " + isAnagram);




    }
}
