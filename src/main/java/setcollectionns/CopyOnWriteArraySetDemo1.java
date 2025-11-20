package setcollectionns;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetDemo1 {
    public static void main(String[] args) {
        // Thread safe Set implementation
        // It is part of java.util.concurrent package
        //Copy-On-Write Mechanism
        // No Duplicate Elements
        // Suitable for scenarios where read operations are more frequent than write operations
        // No ConcurrentModificationException
        // Iterators do not reflect Modifications
        // Higher Memory Consumption

        CopyOnWriteArraySet<Integer> copyOnWriteSet = new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();

        for(int i = 1; i <= 5; i++){
            copyOnWriteSet.add(i);
            concurrentSkipListSet.add(i);
        }
        System.out.println("CopyOnWriteArraySet: " + copyOnWriteSet);
        System.out.println("ConcurrentSkipListSet: " + concurrentSkipListSet);

        System.out.println("\nIteratating and modifying CopyOnWriteAraySet: ");
        for(Integer num : copyOnWriteSet){
            System.out.println("Number: " + num);
            copyOnWriteSet.add(6); // No ConcurrentModificationException
        }
        System.out.println("After modification CopyOnWriteArraySet: " + copyOnWriteSet);


        System.out.println("\nIteratating and modifying ConcurrentSkipListSet: ");
        for(Integer num : concurrentSkipListSet){
            System.out.println("Reading from ConcurrentSkipListSet: " + num);
            // attempting to modify the set during iteration
            concurrentSkipListSet.add(6); // No ConcurrentModificationException
        }
        System.out.println("After modification CopyOnWriteArraySet: " + concurrentSkipListSet);
    }
}
