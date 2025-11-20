package arraylist;

import java.util.ArrayList;
import java.util.List;

public class QuickCode {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        // Add elements to the list
        list.add("Java");
        list.add("Programming");
        list.add("Hello");
        list.add("World");

        // call the printList method to Print the list items
        printList(list);

        // call the sum method to print the sum of two integers

        int result = sum(10, 20);
        System.out.println(sum(1, 2));
        System.out.println("Sum : " +result);

    }

    /**
     * Prints the list items
     *
     * @param list list of strings
     */


    public static void printList(List<String> list) {
        // Enhanced for loop  the list items
        for (String item : list) {
            System.out.println(item);
        }
    }

    /**
     * Returns the sum of two integers
     *
     * @param a first integer
     * #param b second integer
     *
     * @return sum of a and b
     */

    public static int sum(int a, int b) {
        return a + b;
    }
}
