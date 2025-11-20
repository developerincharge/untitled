package streams;

import java.util.*;
import java.util.stream.Collectors;

public class CollectorsDemo {

    public static void main(String[] args) {
   // Collectors is a utility class
   // provides a set of methods to create a common collectors
   // 1. Collecting to a List
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
        List<String> res  = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(res);

    // 2. Collecting to a Set
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5, 6);
        Set<Integer> set = numbers.stream().collect(Collectors.toSet());
        System.out.println(set);

    // 3. Collecting to a Specified Collection
        names.stream().collect(Collectors.toCollection(() ->new ArrayDeque<>()));

    // 4. Joining Strings
        String concatenatedNames = names.stream().map(String::toUpperCase).collect(Collectors.joining(", "));
        System.out.println(concatenatedNames);

    // Summarizing Data
    // Generates statistical summary ( count, sum, min, average, max)

     List<Integer> num = Arrays.asList(2, 3, 4, 5, 7, 11);
     IntSummaryStatistics stats = num.stream().collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("Count  : "+stats.getCount());
        System.out.println("Sum  :  "+stats.getSum());
        System.out.println("Min :  "+stats.getMin());
        System.out.println("Average  :  "+stats.getAverage());
        System.out.println("Max "+stats.getMax());

     // 6. Calculating Averages
        Double average = num.stream().collect(Collectors.averagingInt(x -> x));
        System.out.println("Average  :  "+average);

    // 7. Counting Element
        Long count = num.stream().collect(Collectors.counting());
        System.out.println(count);

    // 8. Grouping Elements

    List<String> words = Arrays.asList("Hello", "World", "java", "streams","collecting");
        Map<String, List<String>> mapUpper = words.stream().collect(Collectors.groupingBy(String::toUpperCase));
        System.out.println(mapUpper);
        System.out.println(words.stream().collect(Collectors.groupingBy(x ->x.length())));
        System.out.println(words.stream().collect(Collectors.groupingBy(String::length)));
        System.out.println(words.stream().collect(Collectors.groupingBy(String::length, Collectors.counting())));
        TreeMap<Integer, Long> treeMap =
                words.stream().collect(
                Collectors.groupingBy(
                        String::length,
                        TreeMap::new,
                        Collectors.counting()));
        System.out.println(treeMap);

    // Partitioning Elements
    // Partitions elements into two group(true and false) based on a predicate
        System.out.println(words.stream().collect(Collectors.partitioningBy(x -> x.length() > 5)));

    // 10.  Mapping and Collecting
    //  Applies a mapping function before collecting
      words.stream().collect(Collectors.mapping(x -> x.toUpperCase(), Collectors.toList())).forEach(System.out::println);

    // Example 1:  Collecting Elements by length
    List<String> l1 = Arrays.asList("Hello", "World", "java", "streams","collecting");
        System.out.println(l1.stream().collect(Collectors.groupingBy(x -> x.length(), Collectors.counting())));

    // Example 2:  Counting Word Occurrence
        String sentence = "hello world hello java world";
        System.out.println(Arrays.stream(sentence.split(" ")).collect(Collectors.groupingBy(x ->x, Collectors.counting())));

    // Example 3: Partitioning Even and Odd Numbers

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(list.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0)));

    // Example 4:  Summing Values in a Map
    Map<String, Integer> items = new HashMap<>();
    items.put("Apple", 10);
    items.put("Banana", 20);
    items.put("Orange", 15);

    items.values().stream().reduce(Integer::sum).ifPresent(System.out::println);
        System.out.println(items.values().stream().collect(Collectors.summingInt(Integer::intValue)));
        System.out.println(items.values().stream().collect(Collectors.summingInt(x -> x)));

    // Examples 5: Creating a map from Stream Elements
    List<String> fruits = Arrays.asList("Apple", "Banana", "Orange");
        System.out.println(fruits.stream().collect(Collectors.toMap(x ->x.toUpperCase(), x -> x.length())));

    // Example 6:
        List<String> words2 = Arrays.asList("Apple", "Banana", "Orange", "Kiwi", "Banana", "Strawberry", "Orange","Apple");
        System.out.println(words2.stream().collect(Collectors.toMap(k ->k, v ->1, Integer::sum)));



    }
}
