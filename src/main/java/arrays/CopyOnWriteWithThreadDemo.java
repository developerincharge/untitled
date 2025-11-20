package arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteWithThreadDemo {
    public static void main(String[] args) {

        //List<String> sharedList = new ArrayList<>();
        List<String> sharedList = new CopyOnWriteArrayList<>();
        sharedList.add("Item1");
        sharedList.add("Item2");
        sharedList.add("Item3");

        Thread readerThread = new Thread(() -> {
            try {
                while (true) {
                    for (String item : sharedList) {
                        System.out.println("Reading: " + item);
                        Thread.sleep(100); // Simulate some processing time
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("Exception in reader thread: " + e.getMessage());
            }
        });

        Thread writerThread = new Thread(() -> {
            try{
                Thread.sleep(500); // Wait and delay before starting to write
                sharedList.add("Item4");
                System.out.println("Added Item4 to the List.");

                Thread.sleep(500); // Wait and delay before next write
                sharedList.remove("Item1");
                System.out.println("Removed Item1 from the List.");
            }catch(InterruptedException e){
                 e.printStackTrace();
            }
        });
        readerThread.start();
        writerThread.start();
    }
}
