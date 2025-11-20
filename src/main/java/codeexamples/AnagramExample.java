package codeexamples;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AnagramExample {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("cat","tac", "avaj", "tan", "ant", "give", "java", "Look", "Listen", "Silent");
        // Group words by their sorted characters to find anagrams
        List<String> anagrams = list.stream().collect(Collectors.groupingBy(s -> s.chars().sorted()
        .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString())).values()
                .stream().filter(group -> group.size() > 1).flatMap(List::stream).toList();
        // Print the anagrams
        System.out.println("Anagrams: " + anagrams);
    }

}
