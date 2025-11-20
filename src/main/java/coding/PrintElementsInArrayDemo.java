package coding;

import java.util.Arrays;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;


public class PrintElementsInArrayDemo {

    public static void main(String[] args) {

        String[] arr = {"Hello", "World", "Java", "Coding"};
        int intArray[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int [][] twod = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        // traditional way
        for(int i=0; i < arr.length; i++) {
            System.out.println("Using Classic for loop : " + arr[i]);
        }
        //  enhanced for loop
            for(String s : arr){
                System.out.println("Using Enhanced for loop : " +s);
            }

        //  using Arrays.asList method
            System.out.println("Using  Arrays.asList  method  : "+Arrays.asList(arr));
            System.out.println("Using Arrays.asList int value : "+Arrays.toString(intArray));

            System.out.println("Using  Arrays.toString  method  : "+Arrays.toString(arr));
            System.out.println("Using  Arrays.toString  method  : "+Arrays.toString(intArray));
            System.out.println("Using  Arrays.toString  method  : "+Arrays.deepToString(twod));
            Arrays.asList(arr).stream().forEach(s -> System.out.println("Using Stream method : "+s));


            System.out.println("#### stream and ForEach method  ####");
             //  2nd method
            Arrays.asList(arr).stream().forEach(System.out::println);

            System.out.println("#### stream and ForEach method  ####");
            //  3rd method
            Stream.of(arr).forEach(System.out::println);

            System.out.println("#### stream and ForEach method  ####");
            //  4th method
            Stream.of(arr).forEach(element -> System.out.println(element));



    }
}
