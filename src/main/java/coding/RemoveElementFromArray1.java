package coding;

import java.util.Arrays;

public class RemoveElementFromArray1 {

    public static void main(String[] args) {

        int [] originalArray = {1, 2, 3, 4, 5, 6};
        int elementToRemove = 3;
        int [] newArray = removeElement(originalArray, elementToRemove);
        System.out.println("Original array: " + Arrays.toString(originalArray));
        System.out.println("Array after removing " + elementToRemove + " :   " + Arrays.toString(newArray));
    }

    private static int[] removeElement(int[] originalArray, int elementToRemove) {
        int[] newArray = new int[originalArray.length - 1];
        int index = 0;
        for (int num : originalArray) {
            if (num != elementToRemove) {
                newArray[index++] = num;
            }
        }
        return newArray;
    }
}