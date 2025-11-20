package coding;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenListOfString {

    public static void main(String[] args) {

        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("one", "four", "two", "three"),
                Arrays.asList("three", "two","five", "four")
        );

//        List<String> flattenedList = listOfLists.stream()
//                .flatMap(List::stream)
//                .toList();

        List<String> flattenedList = listOfLists.stream()
                .flatMap(Collection::stream)
                .distinct() // remove duplicates
                .sorted()
                .collect(Collectors.toList());

        System.out.println(flattenedList);
    }
}
