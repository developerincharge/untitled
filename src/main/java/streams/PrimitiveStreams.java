package streams;

import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrimitiveStreams {
    public static void main(String[] args) {

        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        //Arrays.stream(numbers).forEach(System.out::println);
        IntStream intStream = Arrays.stream(numbers);
        System.out.println(Arrays.toString(intStream.toArray()));
        //System.out.println(intStream.takeWhile(x -> x < 10).count());

        System.out.println(IntStream.range(2, 8).boxed().collect(Collectors.toList()));
        System.out.println(IntStream.rangeClosed(2, 8).boxed().collect(Collectors.toList()));

        IntStream.of(1, 2, 3, 4, 5).forEach(System.out::println);

        new Random().doubles(5).boxed().forEach(System.out::println);
    }
}
