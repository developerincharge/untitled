package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TerminalOps {

    public static void main(String[] args) {

        List<Integer>  list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

     // 1. collect
        list.stream().skip(1).collect(Collectors.toList());
        list.stream().skip(1).toList();

    // 2. forEach
      list.stream().forEach(x -> System.out.println(x));

    // 3. reduce : combines elements to produce a single result
        Integer reduced = list.stream().reduce(0, Integer::sum);
        System.out.println(reduced);

    // 4. count

    // 5. anyMatch, allMatch, noneMatch
        boolean iseven = list.stream().anyMatch(x -> x % 2 == 0);
        System.out.println(iseven);

        // allMatch - short-circuit operation processing stops while finds match
        boolean greaterThanZero = list.stream().allMatch(x -> x > 0);
        System.out.println(greaterThanZero);

        // noneMatch - short-circuit operation till iterate all elements
        boolean lessThanZero = list.stream().noneMatch(x -> x < 0);
        System.out.println(lessThanZero);

    // 6. findFirst, findAny - short-circuit operation processing stops while finds first or any
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());

    // 7. toArray()
        Object[] array = Stream.of(1, 2, 3, 4, 5).toArray();

    // 8. min / max
        Stream.of(2, 44, 56, 88).max(Integer::compareTo).ifPresent(System.out::println);
        Stream.of(2, 44, 56, 88).max((o1,o2) ->o1 - o2).ifPresent(System.out::println);
        Stream.of(2, 44, 56, 88).min(Integer::compareTo).ifPresent(System.out::println);
        Stream.of(2, 44, 56, 88).min(Comparator.naturalOrder()).ifPresent(System.out::println);

    // 9. forEachOrdered

        List<Integer> number0 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        System.out.println("Using forEach with parallel steam:  ");
        number0.parallelStream().forEach(System.out::println);
        System.out.println("Using forEachOrdered with parallel steam:  ");
        number0.parallelStream().forEachOrdered(System.out::println);


        // Examples : Filtering and Collecting Names
      List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
        System.out.println(names.stream().filter(x -> x.length() > 3).toList());
    // Example: Squaring and Sorting Numbers
        List<Integer> numbers = Arrays.asList(1, 5, 6, 10, 7, 4,  8, 2, 3, 9);
        System.out.println(numbers.stream().map(x -> x * x).sorted().toList());

    // Examples - Summing Values
        List<Integer> integers = Arrays.asList(1, 5, 6, 10, 7, 4,  8, 2, 3, 9);
        System.out.println(integers.stream().reduce( Integer::sum).get());
        System.out.println(integers.stream().reduce(0, Integer::sum));

    //  Example:  Counting Occurrence of a Character

        String sentence = "a quick brown fox jump over a lazy dog";
        char[] charArray = sentence.toCharArray();
        System.out.println(sentence.chars().filter(x -> x == 'o').count());


        // Example

        Stream<String> stream = names.stream();
        System.out.println(stream.filter(x -> x.length() > 3).toList());

        //stream.map(String::toUpperCase).forEach(System.out::println);

    }
}
