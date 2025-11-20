package coding;

import java.util.*;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FetchNumbersFromList {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(4, 1, 6, 2,  3,  5,  7, 2, 3);
        System.out.println("#############  print the number greater than 5   #############");
        List<Integer> result = numbers.stream()
                .filter(n -> n > 5)
                .collect(Collectors.toList());

        System.out.println(result);


        System.out.println("#############   remove the duplicate element   #############");
        // remove the duplicate from List
        List<Integer>  result1 = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result1);

        System.out.println("#############   find the max and min element   #############");

          // find the max and min  from List
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        System.out.println(max.orElse(null));

        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        System.out.println(min.orElse(null));


        System.out.println("#############   find the first five element   #############");
        // find the first 5 element from List
        List<Integer>  result2 = numbers.stream()
                .limit(5)
                .collect(Collectors.toList());
        System.out.println(result2);

        System.out.println("#############   find the last five element   #############");
        // find the last 5 element from List
        List<Integer>  result3 = numbers.stream()
                .skip(5)
                .collect(Collectors.toList());
        System.out.println(result3);

        System.out.println("#############   find the multiplication of all the element   #############");
        // Multiplication  of all the element from List
        List<Integer> numbers1 = List.of(1, 2, 3, 4, 5, 6);
        Optional<Integer> result4 = numbers1.stream()
                .reduce((a, b) -> a * b);
        System.out.println(result4);

        System.out.println("###########   check all the element is greater than 0   #############");
        // check all the element is greater than 0
        boolean result5 = numbers1.stream()
                .allMatch(n -> n > 0);
        System.out.println(result5);


        System.out.println("###########   check all the element is greater than 5   #############");
        // check any element is greater than 5
        boolean result6 = numbers1.stream()
                .anyMatch(n -> n > 5);
        System.out.println(result6);

        System.out.println("##########   check any element is less than 0   ###########");
        // check any element is less than 0
        boolean result7 = numbers1.stream()
                .noneMatch(n -> n < 0);
        System.out.println(result7);

        System.out.println("##########  find the average of all the element from List   ##########");
        // find the average of all the element from List
        double average = numbers1.stream()
                .collect(Collectors.averagingInt(n -> n));
        System.out.println(average);


        System.out.println("#####  find the average of doubles of all the element from List   ######");

        List<Double> prices = Arrays.asList(10.5, 20.0, 30.75, 40.5, 50.75, 60.25, 70.5 );
        DoubleSummaryStatistics stats = prices.stream()
                .collect(Collectors.summarizingDouble(Double::doubleValue));
        System.out.println(stats.getAverage());


        System.out.println("###########  find the even and odd number from List   #############");
        // find the even and odd number from List
        numbers1.stream().filter(n -> n %2 == 0).forEach(s -> System.out.println("even : "+ s));
        System.out.println("###########");


        numbers1.stream().filter(n -> n %2 != 0).forEach(s -> System.out.println("odd : "+ s));

        System.out.println("###########  find the even and odd number from List   #############");
        // find the even and odd number from List
        Map<Boolean, List<Integer>> result9 = numbers1.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(result9);

        System.out.println("###########  find the first element from List number from List   #############");
        // find the first element from List number from List
        prices.stream().findFirst().ifPresent(System.out::println);

        System.out.println("###########  count the element from List   #############");
        // count the element from List
        System.out.println(numbers1.stream().count());

        System.out.println("###########  find the duplicate element from List   #############");
        // find the duplicate element from List
        Set<Integer> temp = new HashSet<>();
        numbers.stream().filter(num -> !temp.add(num)).forEach(System.out::println);

        System.out.println("###########  sort the element from List   #############");
        // sorting all the elements
        numbers.stream().sorted().forEach(s -> System.out.print(" "+s));
        System.out.println();

        Stream.concat(numbers.stream(), numbers1.stream()).forEach(s -> System.out.print(" "+s));

        System.out.println();
        System.out.println("###########  Generate random numbers   #############");

        // print five random numbers
        Random random = new Random();
        IntStream.generate(random::nextInt).limit(5).forEach(System.out::println);

    }
}
