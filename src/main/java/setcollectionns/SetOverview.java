package setcollectionns;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetOverview {
    public static void main(String[] args) {
        System.out.println("Set Overview");
        // Set is a collection that contains no duplicate elements.
        // It models the mathematical set abstraction.
        // The Set interface extends the Collection interface.
        // time complexity for basic operations like add, remove, contains and size is O(1) on average.
        // Map --> Hashmap, LinkedHashMap, TreeMap, EnumMap
        // Set --> HashSet, LinkedHashSet, TreeSet, EnumSet

        Set<Integer> set = new HashSet<>();
        set.add(3);
        set.add(1);
        set.add(2);
        set.add(2); // Duplicate element, will not be added
        System.out.println("Set elements: " + set);


        Set<Integer> set1 = new TreeSet<>();
        set1.add(30);
        set1.add(10);
        set1.add(20);
        set1.add(40);
        set1.add(20); // Duplicate element, will not be added
        System.out.println("Set elements: " + set1);

        // for thread safety use Collections.synchronizedSet(new HashSet<>());
        // for thread safety use ConcurrentSkipListSet(new HashSet<>())

        Set<Integer> integers = Collections.synchronizedSet(set);
    }
}
