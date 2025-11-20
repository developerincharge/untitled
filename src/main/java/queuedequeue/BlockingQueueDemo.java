package queuedequeue;

import java.util.Comparator;
import java.util.Queue;
import java.util.concurrent.*;

public class BlockingQueueDemo {
    public static void main(String[] args) {
         // BlockingQueue is a part of java.util.concurrent package
         // simplify concurrency problem like to implement producer-consumer scenario
         // It is thread-safe and supports operations that wait for the queue to become non-empty when retrieving an element
         // and wait for space in queue to become available (non-empty), when storing an element.
         // standard queue --> FIFO (First In First Out) order(immediately processed)
            // empty --> if the queue is empty, the consumer thread will get null or remove  or exception based on the method used (no waiting).
            // full --> if the queue is full, the producer thread will get exception or return false based on the method used (no waiting).
            // BlockingQueue --> If the queue is empty, the consumer thread will be blocked until an
            // element becomes available. Similarly, if the queue is full, the producer thread will be blocked until space
        // Common implementations are ArrayBlockingQueue, LinkedBlockingQueue, PriorityBlockingQueue, etc.
        // Blocking queue
          // 1. put() : Blocks if the queue is full until space available the inserts the specified element into this queue, waiting if necessary for space to become available.
          // 2. take() :Blocks if the queue is empty until it retrieves and removes the head of this queue, waiting if necessary until an element becomes available.
          // 3. offer(E e, long timeout, TimeUnit unit) : Waits for space to become available then inserts the specified element into this queue,
          //    waiting up to the specified wait time if necessary for space to become available.
          // 4. poll(long timeout, TimeUnit unit) : Retrieves and removes the head of this queue,
          //    waiting up to the specified wait time if necessary for an element to become available.

           BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
           // A bounded blocking queue backed by an array. Once created, the capacity cannot be changed.
//              Thread producerThread = new Thread(new Producer(queue));
//              Thread consumerThread = new Thread(new Consumer(queue));
//                producerThread.start();
//                consumerThread.start();


        BlockingQueue<Integer> queue2 = new LinkedBlockingQueue<>(10);
        // An optionally-bounded blocking queue backed by linked nodes. If no capacity is specified, it will be Integer.MAX_VALUE.
        // Higher throughput than ArrayBlockingQueue, Higher concurrency between producers and consumers
//        Thread producerThread2 = new Thread(new Producer(queue2));
//        Thread consumerThread2 = new Thread(new Consumer(queue2));
//        producerThread2.start();
//        consumerThread2.start();

        BlockingQueue<String> queue3 = new PriorityBlockingQueue<>(11, Comparator.reverseOrder());
        // unbounded blocking queue that uses the same ordering rules as java.util.PriorityQueue and supplies blocking retrieval operations.
        //Binary Heap as array data structure and cam grow dynamically as needed.
        // Head is based on their natural ordering or by a Comparator provided like priority queue in a that construction time
        // put() will never block since the queue is unbounded.
        try {
            queue3.put("Apple");
            queue3.put("Orange");
            queue3.put("Banana");
            queue3.put("Grapes");
            queue3.put("Pear");
            queue3.put("Strawberry");

            System.out.println("PriorityBlockingQueue elements in order of priority:");
            while (!queue3.isEmpty()) {
                System.out.println(queue3.take());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Thread interrupted");
        }
    }

}



class Producer implements Runnable {
    private BlockingQueue<Integer> queue;
    private int value = 0;

    public Producer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {

        while (true) {
            try {
                System.out.println("Producer produced: " + value);
                queue.put(value++);
                Thread.sleep(1000); // Simulate time taken to produce an item
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Producer interrupted");
            }
        }
    }
}
class Consumer implements Runnable {
    private BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Integer value = queue.take();
                System.out.println("Consumer consumed: " + value);
                Thread.sleep(2000); // Simulate time taken to consume an item
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer interrupted");
            }
        }
    }

}
