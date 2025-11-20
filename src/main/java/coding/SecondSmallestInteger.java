package coding;

import java.util.Arrays;

public class SecondSmallestInteger {

    public static void fetchSecondSmallest(int[] arr) {

        int secondSmallestElement =  Arrays.stream(arr)
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Array doesn't have smallest elements" ));
        System.out.println("2nd smallest element is : " +secondSmallestElement);

    }

    public static void main(String[] args) {

        int[] numbers = {5, 2, 4, 9, 7 , 8, 3, 2, 1, 1, 11};

        fetchSecondSmallest(numbers);
    }
}
