package codeexamples;

import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        // create an array from which you want to remove an element.

        int[] originalArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        // create a variable that holds of the elements that need to be removed from original array.
        int elementToRemove = 2 ;


        int[] newArray = remove(originalArray, elementToRemove);
        System.out.println("Original Array: " + java.util.Arrays.toString(originalArray));
        System.out.println("New Array elements " + java.util.Arrays.toString(newArray));

    }

    // create a method that takes an array and an element as a parameter.
    public static int[] remove(int[] array, int element){
        int[] newArray = new int[array.length - 1];
        int index = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] != element){
                newArray[index] = array[i];
                index++;
            }
        }
        return newArray;
    }

}
