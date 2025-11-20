package hashmap;

import java.util.*;
import java.util.stream.Collectors;

public class ImmutableMapDemo {
    public static void main(String[] args) {




          Map<String, Integer> map = new HashMap<>();
            map.put("A", 1);
            map.put("B", 2);
            map.put("C", 3);
        System.out.println("Original Map: " + map);
        Map<String, Integer> map1 = Collections.unmodifiableMap(map);
        System.out.println("Immutable Map: " + map1);
       // map.put("D", 4);
      //  System.out.println("After modifying original map: " + map1);
        // Attempting to modify the immutable map will throw an UnsupportedOperationException
        try {
            map1.put("D", 4);
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify immutable map: " + e.getMessage());
        }

      // Using Map.of() to create an immutable map (Java 9 and later)
        Map<Integer, String> map2 = Map.of(1, "One", 2, "Two", 3, "Three");
       // limited only for ten pairs of key-values
        //map2.put(4, "Four"); // This will also throw UnsupportedOperationException
        System.out.println("Immutable Map using Map.of(): " + map2);
        Map<String, Integer> integerMap = Map.ofEntries(
                Map.entry("A", 1), Map.entry("B", 2), Map.entry("C", 3), Map.entry("D", 4), Map.entry("E", 5),
                Map.entry("F", 6), Map.entry("G", 7), Map.entry("H", 8), Map.entry("I", 9), Map.entry("J", 10),
                Map.entry("K", 11), Map.entry("L", 12), Map.entry("M", 13), Map.entry("N", 14), Map.entry("O", 15),
                Map.entry("P", 16), Map.entry("Q", 17), Map.entry("R", 18), Map.entry("S", 19), Map.entry("T", 20),
                Map.entry("U", 21), Map.entry("V", 22), Map.entry("W", 23), Map.entry("X", 24), Map.entry("Y", 25),
                Map.entry("Z", 26), Map.entry("AA", 27), Map.entry("AB", 28)
        );

        System.out.println("Original Immutable Map: " + integerMap);

        // Sort by keys
        Map<String, Integer> sortedByKey = sortMapByKey(integerMap);
        System.out.println("Sorted by Keys: " + sortedByKey);

        // Sort by values
        Map<String, Integer> sortedByValue = sortMapByValue(integerMap);
        System.out.println("Sorted by Values: " + sortedByValue);

        // Sort by keys reverse
        Map<String, Integer> sortedByKeyReverse = sortMapByKeyReverse(integerMap);
        System.out.println("Sorted by Keys (Reverse): " + sortedByKeyReverse);
    }

    public static Map<String, Integer> sortMapByKey(Map<String, Integer> map) {
        return map.entrySet()
                .stream()
                .sorted((e1, e2) -> e1.getKey().compareTo(e2.getKey()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public static Map<String, Integer> sortMapByValue(Map<String, Integer> map) {
        return map.entrySet()
                .stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    public static Map<String, Integer> sortMapByKeyReverse(Map<String, Integer> map) {
        return map.entrySet()
                .stream()
                .sorted((e1, e2) -> e2.getKey().compareTo(e1.getKey()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }
}
