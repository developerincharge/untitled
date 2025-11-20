package coding;

import java.util.Arrays;
import java.util.stream.IntStream;

public class RemoveElementFromArray2 {
    public static void main(String[] args) {
        int[] originalArray = {1, 2, 3, 4, 5, 6};
        int elementToRemove = 3;

        int[] newArray = IntStream.of(originalArray)
                .filter(num -> num != elementToRemove)
                .toArray();

        System.out.println("Original array: " + Arrays.toString(originalArray));
        System.out.println("Array after removing " + elementToRemove + ": " + Arrays.toString(newArray));
    }
}
