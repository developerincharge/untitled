package queuedequeue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;

public class SynchronousQueueDemo {
    public static void main(String[] args) {
        System.out.println("SynchronousQueueDemo");

        BlockingQueue<String> queue = new SynchronousQueue<>();
        // each insert operation must wait for a corresponding remove operation by another thread and voce versa.
        //  It can not store elements as it does not have any internal capacity, at most capacity of one element.
        // useful when you want to hand off tasks between threads directly without any buffering.
        Thread producer = new Thread(()->{
            try {
                System.out.println("Producer is waiting to transfer....");
                queue.put("Hello from Producer  !!");
                System.out.println("Producer  has transfered the message.");
            } catch (InterruptedException e) {
                System.err.println("Producer interrupted");
            }
        });

        Thread consumer = new Thread(()->{
            try {
                System.out.println("Consumer is waiting to receive message....");
                String message = queue.take();
                System.out.println("Consumer received: " + message);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Consumer interrupted");
            }
        });
        consumer.start();
        producer.start();
    }
}
