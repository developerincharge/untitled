package sortedmaps;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

public class SortedDemo {
    public static void main(String[] args) {
        System.out.println("Sorted Demo");

        SortedMap<Integer, String> sortedMap = new TreeMap<>((a,b) -> b - a);
        sortedMap.put(1, "A");
        sortedMap.put(3, "C");
        sortedMap.put(2, "B");
        sortedMap.put(5, "E");
        sortedMap.put(4, "D");
        System.out.println("Sorted Map  :  " + sortedMap);
//        for (Map.Entry<Integer, String> entry : sortedMap.entrySet()) {
//            System.out.println(entry.getKey() + "  :  " + entry.getValue());

            System.out.println("First Key  :  "+sortedMap.firstKey());
            System.out.println("Last Key  :  "+sortedMap.lastKey());
            System.out.println("Head Map  :  "+sortedMap.headMap(3));
            System.out.println("Tail Map  :  "+sortedMap.tailMap(3));
            System.out.println("Sub Map  :  "+sortedMap.subMap(5,2));




    }
}
