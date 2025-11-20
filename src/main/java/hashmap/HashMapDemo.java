package hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {
    public static void main(String[] args) {

        System.out.println("HashMap Demo");

        HashMap<Integer, String> map = new HashMap<>();
        map.put(31, "Assad");
        map.put(12, "Nargis");
        map.put(3, "Tariq");

        System.out.println("Initial Map: " + map);

        String student = map.get(12);
        System.out.println("Student with key 12: " + student);
        String s = map.get(69);
        System.out.println("Student with key 69: " + s);

        map.put(12, "Nargis Rizvi");
        System.out.println("Updated Map: " + map);

        System.out.println("Ckecking the Key 12: " + map.containsKey(12));
        System.out.println("Ckecking the value Nargis Rizvi: " + map.containsValue("Nargis Rizvi"));
        //Set<Integer> keys = map.keySet();
       // System.out.println("Keys in the map: " + keys);
        for(int i : map.keySet()) {
            System.out.println("Key: " + i + " -> Value: " + map.get(i));
        }
            Set<Map.Entry<Integer, String>> entries = map.entrySet();
            for(Map.Entry<Integer, String> entry : entries) {
                entry.setValue(entry.getValue().toUpperCase());
                System.out.println("Key: " + entry.getKey() + " -> Value: " + entry.getValue());
            }
        System.out.println("Map after modifying values to uppercase: " + map);

        }

}
