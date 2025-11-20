package codeexamples;

import java.util.*;

public class AnagramExample1 {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("cat", "tac", "avJa", "tan", "Ant", "give", "java", "Look");

        // Map to group anagrams
        Map<String, Set<String>> anagramGroups = new HashMap<>();

        // Group words by their canonical anagram form
        for (String word : words) {
            String key = getAnagramKey(word);
            anagramGroups.computeIfAbsent(key, k -> new HashSet<>()).add(word);
        }

        // Filter and print groups with more than one anagram
        System.out.println("Anagram groups:");
        anagramGroups.values().stream()
                .filter(group -> group.size() > 1)
                .forEach(System.out::println);
    }

    // Helper method to create a key for anagram grouping
    private static String getAnagramKey(String word) {
        char[] chars = word.toLowerCase().toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }

}
