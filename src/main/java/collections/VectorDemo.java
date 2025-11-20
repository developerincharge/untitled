package collections;

import java.util.Vector;

public class VectorDemo {

    public static void main(String[] args) {
        // Synchronised - Thread Safe
        Vector<Integer> list = new Vector<>();
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    list.add(i);
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 1000; i++) {
                    list.add(i);
                }
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Size of list: " + list.size()); // Should be 2000 it is thread-safe

    }
}
