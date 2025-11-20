package arraylist;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CountOfItemsInStringArray {

    public static void main(String[] args) {
        System.out.println();

        // Input array
        String[] items = {"Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil"};

        System.out.println("Calculate duplicate items : " + Arrays.toString(items));


        // map to store the frequency of each item
        Map<String, Integer> countItem = new HashMap<>();

        // Count occurrences of each item using helper methods
        Arrays.stream(items).forEach(item -> countItem.put(item, countItem.getOrDefault(item, 0) + 1));

        // Count occurrences of each item using traditional loop
/*        for (String item : items) {
            if (countItem.containsKey(item)) {
                countItem.put(item, countItem.get(item) + 1);
            } else {
                countItem.put(item, 1);
            }
        }*/

        // Sort the map by keys using TreeMap
        TreeMap<String, Integer> sortedItems = new TreeMap<>(countItem);

        // Print the result using stream helper method
         sortedItems.forEach((key, value) -> System.out.println(key + " -> " + value));

        // Print the result using traditional loop
//        for (Map.Entry<String, Integer> entry : sortedItems.entrySet()) {
//            System.out.println(entry.getKey() + " -> " + entry.getValue());
//        }


    }
}
