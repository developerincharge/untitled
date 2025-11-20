package codeexamples;

import java.util.Arrays;

public class InsertElementAtIndex {

    public static void main(String[] args) {

        int[] originalArray = {10, 20, 30, 40, 50};
        int index = 2; // Index at which the element will be inserted
        int valueToInsert = 25;

        System.out.println("Original Array: " + Arrays.toString(originalArray));

        // Call the method to insert element
        int[] newArray = insertValue(originalArray, index, valueToInsert);

        System.out.println("##### After insertion at index location 2 #####");

        System.out.println("Array after insertion: " + Arrays.toString(newArray));
    }

    public static int[] insertValue(int[] originalArray, int index, int valueToInsert) {
        if (index < 0 || index > originalArray.length) {
            throw new IllegalArgumentException("Invalid index location");
        }

        // Create a new array with size +1
        int[] newArray = new int[originalArray.length + 1];

        // Copy elements up to the index
        for (int i = 0; i < index; i++) {
            newArray[i] = originalArray[i];
        }

        // Insert the new element
        newArray[index] = valueToInsert;

        // Copy the remaining elements
        for (int i = index; i < originalArray.length; i++) {
            newArray[i + 1] = originalArray[i];
        }

        return newArray;


        // another method


      /*  for(int i= 0; i < originalArray.length; i++) {
            System.out.println(originalArray[i]);

        }
        System.out.println("##### After insertion at index 2 #####");

        for(int i=originalArray.length-1; i>location; i--) {

            originalArray[i] = originalArray[i-1];
        }
        originalArray[location] = valueToInsert;

        for(int i : originalArray){
            System.out.println(" "+i);
        }*/
    }
}

