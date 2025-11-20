package queuedequeue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue1 = new LinkedList<>();
        queue1.add(10);
        queue1.add(20);
        queue1.add(30);
        System.out.println(queue1);
        System.out.println("Accessing top element : "+ queue1.element());
        System.out.println("Is List Empty : "+queue1.isEmpty());
        System.out.println("Size of  List  :"+queue1.size());


        System.out.println("Remove the top Element : "+queue1.remove());
        System.out.println("Polling the List and remove : "+queue1.poll());
        System.out.println(queue1);

        System.out.println("Accessing top element : "+ queue1.element()); // throws exception if queue1 is empty
        System.out.println("Peeking inside the queue1 : "+queue1.peek());
        System.out.println("Polling the List and remove : "+queue1.poll());
        System.out.println(queue1);
      //  System.out.println("Accessing top element : "+ queue1.element()); // throws exception if queue1 is empty
        queue1.add(40);
        System.out.println("Inside the queue1 : "+queue1);

        Queue<Integer> queue2 = new ArrayBlockingQueue<>(2);
        queue2.add(10);
        queue2.offer(20);
        System.out.println("Inside the queue2 : "+queue2);
        //queue2.add(30); // throws exception
        boolean res = queue2.offer(30); // returns false
        System.out.println("Result of offer when queue is full : "+res);





    }
}
