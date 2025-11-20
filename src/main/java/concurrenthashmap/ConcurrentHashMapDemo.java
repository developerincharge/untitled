package concurrenthashmap;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {
        System.out.println("ConcurrentHashMap Demo");

        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        // In Java 7 --> segments based locking --> 16 segments --> coarser locking --> smaller concurrency
        // Only the segments being written to or read from are locked
        // read: do not require locking unless there is a write operation happening concurrently
        // write: only the segment being written to is locked, allowing other segments to be accessed

        // In Java 8 --> Bucket based locking --> finer locking
        // Each bucket has its own lock, allowing for higher concurrency
        // read: do not require locking unless there is a write operation happening concurrently
        // write: only the bucket being written to is locked, allowing other buckets to be accessed
        // Compare-And-Swap approach --> CAS --> optimistic locking --> no locking except during resizing
        // resizing: entire map is locked during resizing operation

    }
}
