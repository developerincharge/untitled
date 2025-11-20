package codeexamples;

import java.util.Arrays;

public class SkipElementsByIndex {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int[] indexesToSkip = {1, 3};
        int[] filteredArray = Arrays.stream(arr)
                .filter(num -> Arrays.stream(indexesToSkip)
                .anyMatch(idx -> arr[idx] == num))
                .toArray();
        System.out.println("Filtered Array: " + Arrays.toString(filteredArray));
    }
}

