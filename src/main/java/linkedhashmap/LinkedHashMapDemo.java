package linkedhashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        LinkedHashMap<String, Integer> linkedHasMap = new LinkedHashMap<>(11, 0.3f, true);//double linked list maintain insertion order
        //HashMap<String, Integer> hashMap = new HashMap<>();
        linkedHasMap.put("Orange", 10);
        linkedHasMap.put("Apple", 20);
        linkedHasMap.put("Guava", 13);

        linkedHasMap.get("Apple");
        linkedHasMap.get("Orange");

        for(var item : linkedHasMap.entrySet()){
            System.out.println(item.getKey() + ":  -> " + item.getValue());
        }

        HashMap<String, Integer> hashMap = new HashMap<>();
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(hashMap);
        hashMap.put("Syed", 91);
        hashMap.put("Aftab", 80);
        hashMap.put("Khan", 78);

        Integer res = hashMap.getOrDefault("Rizvi", 0);
        System.out.println(res);
        hashMap.putIfAbsent("Syed", 95);
        System.out.println(hashMap);
    }
}
