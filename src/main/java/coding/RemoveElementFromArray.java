package coding;

import java.util.Arrays;

public class RemoveElementFromArray {
    public static void main(String[] args) {

        int [] originalArray = {1, 2, 3, 4, 5, 6};
        int elementToRemove = 3;
        int [] newArray = removeElement(originalArray, elementToRemove);
        System.out.println("Original array: " + Arrays.toString(originalArray));
        System.out.println("Array after removing " + elementToRemove + " :   " + Arrays.toString(newArray));
    }

    public static int[] removeElement(int[] array, int element) {
        // Count how many elements we need to keep
        int count = 0;
        for (int num : array) {
            if (num != element) {
                count++;
            }
        }

        // Create new array with the correct size
        int[] result = new int[count];

        // Fill the new array
        int index = 0;
        for (int num : array) {
            if (num != element) {
                result[index++] = num;
            }
        }

        return result;
    }
}