package queuedequeue;

import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        System.out.println("Priority Queue Demo");
        // part of the Queue interface
        // elements are ordered based on their priority not in sorted order
        // lower the number higher the priority
        // not based on the insertion order
        // does not allow null values
        // not synchronized

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(15);
        pq.add(10);
        pq.add(30);
        pq.add(5);
        pq.add(20);
        System.out.println("Priority Queue: " + pq); // not sorted
        while(!pq.isEmpty()){
            System.out.println("Removing Elements: " + pq.remove());
        }
        System.out.println("After remove() that's what left in Queue: " + pq.poll());
        // what's the internal working
        // PriorityQueue is implemented as a min-heap by default (for natural ordering)


    }
}
