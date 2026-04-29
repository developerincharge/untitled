package codeexamples;
import java.util.Arrays;

public class EvenOrOddNumbers {
    // Removing even numbers from an array
    public static void main(String[] args) {

            int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};
            int[] filteredArray = Arrays.stream(arr)
                    //.filter(num -> num % 2 == 0)  // even
                    .filter(num -> num % 2 != 0)  // odd
                    .toArray();
            System.out.println("Filtered Array: " + Arrays.toString(filteredArray));

    }
}
