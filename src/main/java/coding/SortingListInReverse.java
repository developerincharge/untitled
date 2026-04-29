package coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingListInReverse {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("John", "Jill", "Bob", "Jane", "Alice",  "Joe", "Doe");

//        List<String> sortedNames = names.stream()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());

        List<String> sortedNames = names.stream()
                .sorted((s1, s2) -> s2.compareTo(s1))
                .collect(Collectors.toList());

        System.out.println(sortedNames);

    }
}
