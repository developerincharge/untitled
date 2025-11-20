package hashmap;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {
        Hashtable<Integer, String> hashTable = new Hashtable<>();
        // Hashtable all methods are synchronized and thread-safe
        // Hashtable does not allow null key or null value
        // legacy class not in use, part of original java.util and is generally slower than HashMap
        // replaced with ConcurrentHashMap in modern applications
        // it uses binary search tree or linked list for collision resolution when thread-safety is required and nulls are not needed

        hashTable.put(1, "Apple");
        hashTable.put(2, "Banana");
        hashTable.put(3, "Orange");
        System.out.println("Hashtable: " + hashTable);
        System.out.println("Value for key 2: " + hashTable.get(2));
        hashTable.contains("Apple");
        hashTable.contains(4);
        hashTable.remove(3);
        System.out.println("Hashtable after removing 3: " + hashTable);
      //  hashTable.put(4, null); // This will throw NullPointerException
      //  hashTable.put(null, "Grapes"); // This will also throw NullPointerException

        Hashtable<Integer, String> map = new Hashtable<>();
        // HashMap is not synchronized and not thread-safe
        // HashMap allows one null key and multiple null values
        // generally faster than Hashtable
        // it uses linked list or balanced tree for collision resolution
         Thread thread1 = new Thread(() -> {
                for (int i = 1; i <= 1000; i++) {
                    map.put(i, "Thread 1 Value: " + i);
                }
         });
            Thread thread2 = new Thread(() -> {
                    for (int i = 1001; i <= 2000; i++) {
                        map.put(i, "Thread 2 Value: " + i);
                    }
            });
            thread1.start();
            thread2.start();
            try {
                    thread1.join();
                    thread2.join();
            } catch (InterruptedException e) {
                   Thread.currentThread().interrupt();
            }
        System.out.println("HashMap size after concurrent modifications: " + map.size());
    }
}
