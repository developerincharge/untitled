package coding;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PeekInStream {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("apple", "banana", "orange", "grape");

        List<String> result = words.stream()
                .peek(list -> System.out.println())
             ///   .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}

