package hashmap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {
    public static void main(String[] args) {

        NavigableMap<Integer,String> map = new TreeMap<>();
        map.put(1,"A");
        map.put(2,"B");
        map.put(3,"C");
        map.put(4,"D");
        map.put(5,"E");

        System.out.println("Original Map  :  "+map);
        System.out.println("Head Map  :  "+map.headMap(3, true));
        System.out.println("Tail Map  :  "+map.tailMap(3, false));
        System.out.println("Sub Map  :  "+map.subMap(2, true,4, false));
        System.out.println("Lower Entry  :  "+map.lowerEntry(3));
        System.out.println("Higher Entry  :  "+map.higherEntry(3));
        System.out.println("Ceiling Entry  :  "+map.ceilingEntry(3));
        System.out.println("Floor Entry  :  "+map.floorEntry(3));
        System.out.println("Poll First Entry  :  "+map.pollFirstEntry());
        System.out.println("Poll Last Entry  :  "+map.pollLastEntry());
        System.out.println("Map after Polling  :  "+map);
        System.out.println("Map the keys in descending order : "+map.descendingKeySet());
    }
}
