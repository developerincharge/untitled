package concurrenthashmap;

import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListDemo {
    public static void main(String[] args) {
        System.out.println("ConcurrentSkipListDemo");

        ConcurrentSkipListMap<String, Integer> cs1 = new ConcurrentSkipListMap<>();
        cs1.put("A", 1);
        cs1.put("C", 3);
        cs1.put("B", 2);
        System.out.println("ConcurrentSkipListMap: " + cs1);

    }
}
