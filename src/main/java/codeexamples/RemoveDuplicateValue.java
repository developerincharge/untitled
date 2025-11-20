package codeexamples;

import java.util.Arrays;

public class RemoveDuplicateValue {

    public static void main(String[] args) {
        System.out.println("Removing Duplicates From Array");

        int[] arr = {6, 7, 8, 8, 9, 10, 10, 11, 12, 13, 14, 15,1, 2, 2, 3, 4, 4, 5, 6, 7, 8, 8, 9, 10, 10, 11, 12, 13, 14, 15, 16, 17, 17, 18, 19, 20, 20, 21, 22, 23, 24, 25};

        System.out.println("Array with Duplicates:" + Arrays.toString(arr));

        // Sort the array (optional if it's already sorted)
        Arrays.sort(arr);

        // Use a temporary array to store unique elements
        int[] temp = new int[arr.length];
        int j = 0;

        // Iterate through the array to remove duplicates
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i];
            }
        }
        // Add the last element
        temp[j++] = arr[arr.length - 1];

        // Copy the unique elements back to the original array
        int[] result = Arrays.copyOf(temp, j);

        // Print the unique array
        System.out.println("Array without Duplicates: " + Arrays.toString(result));


        // Another way to remove the duplicates
        int[] uniqueArray = Arrays.stream(arr)
                .distinct()
                .toArray();
        System.out.println("Another method to remove: " + Arrays.toString(uniqueArray));
    }
}
