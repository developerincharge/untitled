package string;

import java.util.Arrays;

public class SortingSearching {
    public static void main(String[] args) {
        String[] words = {"Python", "Banana", "Javascript", "Elephant", "Java", "Orange", "Java", "Kiwi","C++"};
        Arrays.sort(words);
        System.out.println(Arrays.toString(words));

         int index =Arrays.binarySearch(words, "Java");
          System.out.println("Index of Java is :" + index);

    }
}
