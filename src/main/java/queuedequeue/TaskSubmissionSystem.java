package queuedequeue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TaskSubmissionSystem {
   private static ConcurrentLinkedQueue<String> taskQueue = new ConcurrentLinkedQueue<>();

    public static void main(String[] args) {
        System.out.println("Task Submission System");

        Thread producer = new Thread(() -> {
            while (true) {
                try{
                    taskQueue.add("Task at " + System.currentTimeMillis());
                    System.out.println("Submitted a task. Queue size: " + taskQueue.size());
                    Thread.sleep(500); // simulate time taken to submit a task
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        Thread consumer = new Thread(() -> {
            while (true) {
                try{
                    String task = taskQueue.poll();
                    System.out.println("Processing " + task + ". Queue size: " + taskQueue.size());
                    Thread.sleep(1000); // simulate time taken to process a task
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        producer.start();
        consumer.start();

    }
}
