package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {

    public static void main(String[] args) {

        // feature introduced in java 8
        // process collections of data in a functional and declarative manner
        // Simplify Data Processing
        // Embrace Functional Programming
        // it helps avoids the complexity of threads and helps achieve parallelism
        // Improve Readability and Maintainability
        // Enable Easy Parallelism

        // What is stream ?
        // asequence of elements supporting functional and declarative programming

        // How to use stream ?
        // operations on source, apply intermediate operations and then lastly complete with terminal operation

        // To find odd numbers:
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
       // int count = 0;
        int temp;
        for(int i : numbers){
            if(i % 2 != 0){
               // count++;
            temp = i;
                System.out.println(temp);
            }
        }
       // System.out.println(count);
        System.out.println("################");

        // To find the count of even numbers
        numbers.stream().filter(number -> number % 2 == 0).forEach(System.out::println);
        System.out.println("################");
        System.out.println(numbers.stream().filter(number -> number % 2 == 0).count());

        // Creating Streams
        // 1. From collections
        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> stream = numbers2.stream();
        System.out.println(Arrays.toString(stream.toArray()));

        // 2. From Arrays
        String[] array = {"a","b","c"};
        Stream<String> stream1 = Arrays.stream(array);
        System.out.println(Arrays.toString(stream1.toArray()));

        // 3. Using Stream.of()
        Stream<String> stream2 = Stream.of("a", "b", "c");
        System.out.println(Arrays.toString(stream2.toArray()));

        // 4. Infinite Stream
        Stream<Integer> generate = Stream.generate(() -> 1).limit(10);
        System.out.println(Arrays.toString(generate.toArray()));
        List<Integer> numberList = Stream.iterate(1, x -> x + 1).limit(20).collect(Collectors.toList());
        System.out.println(numberList);


    }
}
