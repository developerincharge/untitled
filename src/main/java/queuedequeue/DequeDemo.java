package queuedequeue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {
    public static void main(String[] args) {
        System.out.println("Double -Ended Queue Demo");

        // allows insertion and removal of elements from both ends
        // versatile than regular queues and stacks because they support
        // all the operations of both data structures

        /* Common Operations:
         * addFirst(E e): Inserts the specified element at the front of the deque.
         * addLast(E e): Inserts the specified element at the end of the deque.
         * offerFirst(E e): Inserts the specified element at the front of the deque
         * if it is possible to do so immediately without violating capacity restrictions.
         * offerLast(E e): Inserts the specified element at the end of the deque
         * if it is possible to do so immediately without violating capacity restrictions.
         * removeFirstOccurrence(Object o): Removes the first occurrence of the specified element
         * from the deque, gives exceptions if not found
         * removeLastOccurrence(Object o): Removes the last occurrence of the specified element
         * from the deque, gives exceptions if not found
         * removeFirst(): Removes and returns the first element of the deque,gives exceptions if not found
         * removeLast(): Removes and returns the last element of the deque,gives exceptions if not found
         * pollFirst(): Retrieves and removes the first element of the deque,
         * or returns null if the deque is empty.
         * pollLast(): Retrieves and removes the last element of the deque,
         * or returns null if the deque is empty.
         * getFirst(): Retrieves, but does not remove, the first element of the deque, or throws an exception if the deque is empty.
         * getLast(): Retrieves, but does not remove, the last element of the deque, or throws an exception if the deque is empty.
         * peekFirst(): Retrieves, but does not remove, the first element of the deque, or returns null if the deque is empty.
         * peekLast(): Retrieves, but does not remove, the last element of the deque, or returns null if the deque is empty.
         * push(E e): Adds an element onto the front of stack represented by this deque(equivalent to addFirst).
         * pop(): removes and return an element from the stack represented by this deque.
         * isEmpty(): Checks if the deque is empty.
         * size(): Returns the number of elements in the deque.
         */

        Deque<Integer> deque1 = new ArrayDeque<>();
          // circular, head and tail connected
        // no need to shift elements, dynamic-resizing, just shift head and tail pointers
         deque1.addFirst(10);
         deque1.addLast(20);
         deque1.offerFirst(5);
         deque1.offerLast(25);
         // deque1: [5, 10, 20, 25]
         System.out.println("Deque1: " + deque1);
         System.out.println("First Element: " + deque1.getFirst());  // output 5
         System.out.println("Last Element: " + deque1.getLast());  // output 25
         System.out.println("Removed First Element: " + deque1.removeFirst()); // output 5
         System.out.println("Poll and Removed Last Element: " + deque1.pollLast()); // output 25
         // output [10, 20]
        for(int num : deque1){
            System.out.println("Remaining Element output: " + num);
        }
         deque1.addLast(10);
         deque1.addFirst(30);
         // deque1: [30, 10, 20, 10]

        System.out.println("Deque1 before removing first occurrence of 10: " + deque1);
        System.out.println("Removed First Occurrence of 10: " + deque1.removeFirstOccurrence(10));
        System.out.println("Deque1 after removing first occurrence of 10: " + deque1);


        // Using LinkedList as Deque , when frequent insertions and deletions are required
         Deque<Integer> deque2 = new LinkedList<>();

    }
}
