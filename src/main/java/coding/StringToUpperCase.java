package coding;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StringToUpperCase {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("apple", "banana", "orange", "banana", "grape");

        List<String> result = words.stream()
                .distinct()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(result);

        words.stream().forEach(word -> System.out.println("Item: " + word));

        List<String> result1 = words
                .stream()
                .map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result1);

        List<String> result2 = words
                .parallelStream()
                .distinct()
                .sorted()
                .map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result2);


        Optional<String> result3 = words.stream()
                .filter(word -> word.startsWith("b"))
                .findFirst();
        System.out.println(result3.get());

        Optional<String> result4 = words.stream()
                .filter(word -> word.startsWith("o"))
                .findAny();
        System.out.println(result4.get());

        String[] result5 = words.stream()
                .toArray(String[]::new);
        System.out.println(Arrays.toString(result5));

       String [] result6 = new String[]{
               words.stream().collect(Collectors.joining(", "))};
        System.out.println(Arrays.toString(result6));

        String [] result7 = new String[]{
                words.stream().collect(Collectors.joining(", ","{","}"))};
        System.out.println(Arrays.toString(result7));



        long count = words.stream()
                .collect(Collectors.counting());
        System.out.println(count);

    }
}
