package codeexamples;

import java.util.Arrays;
import java.util.stream.IntStream;

public class PrintAlternativeNumbers {
    public static void main(String[] args) {

        int [] array = {1,2,3,4,5,6,7,8,9,10};

        System.out.println("Original Array : " +Arrays.toString(array));
        System.out.println("######## Printing an Odd Numbers ########");
        IntStream.range(0, array.length).filter(i -> i % 2 == 0).map(i -> array[i]).forEach(System.out::println);
        System.out.println("########  Printing an Even Numbers #######");
        IntStream.range(0, array.length).filter(i -> i % 2 != 0).map(i -> array[i]-1).forEach(i -> System.out.println(array[i]));

       // IntStream.range(0, array.length).filter(i -> i % 2 == 0).forEach(System.out::print);

    }
}
