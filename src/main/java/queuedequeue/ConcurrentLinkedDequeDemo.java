package queuedequeue;

import java.util.concurrent.ConcurrentLinkedDeque;

public class ConcurrentLinkedDequeDemo {


    public static void main(String[] args) {
        System.out.println("ConcurrentLinkedDeque Demo");

        // non-blocking, thread-safe double -ended queue implementation
        // Compare-And_Safe (CAS) algorithm

        ConcurrentLinkedDeque<String> concurrentLinkedDeque = new ConcurrentLinkedDeque<>();
        concurrentLinkedDeque.add("Element 1");
        concurrentLinkedDeque.addFirst("Element 0");
        concurrentLinkedDeque.addLast("Element 2");
        concurrentLinkedDeque.add("Element 4");
        concurrentLinkedDeque.add("Element 3");
        System.out.println("Deque Elements: "+concurrentLinkedDeque);

        String first = concurrentLinkedDeque.pollFirst();
        System.out.println("Polled First Element: "+first);
        System.out.println("Deque after polling first: "+concurrentLinkedDeque);
        String last = concurrentLinkedDeque.pollLast();
        System.out.println("Polled Last Element: "+last);
        System.out.println("Deque after polling last: "+concurrentLinkedDeque);

        System.out.println("Size of Deque: "+concurrentLinkedDeque.size());

    }
}
