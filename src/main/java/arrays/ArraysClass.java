package arrays;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ArraysClass {
    public static void main(String[] args) {
        int[] arr = {5,7, 2, 3, 8, 4, 1, 9, 6};

        // print alternative numbers
        int array[] = {1,2,3,4,5,6,7,8,9,10};
        IntStream.range(0, array.length).filter(i -> array[i] % 2 == 0).forEach(i -> System.out.print(" "+array[i]));
        System.out.println();
        IntStream.range(0, array.length).filter(i -> i % 2 == 0).map(i -> array[i]).forEach(i -> System.out.print(" "+array[i]));
        System.out.println();
        IntStream.range(0, array.length).filter(i -> array[i] % 2 != 0).forEach(i -> System.out.print(array[i] + " "));
        System.out.println();

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        Arrays.fill(arr, 5);
        System.out.println(Arrays.toString(arr));

        int[] moreArr = {5, 5, 5, 5, 5, 5, 5, 5, 5};
        System.out.println(Arrays.equals(arr, moreArr));


    }
}
