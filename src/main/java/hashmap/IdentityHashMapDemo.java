package hashmap;


import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    public static void main(String[] args) {
        String key1 = new String("key");  // key   hashcode 1001
        String key2 = new String("key");  // key   hashcode 1002
          // even though key1.equals(key2) is true, they are different objects in memory
        System.out.println(System.identityHashCode(key1));
        System.out.println(System.identityHashCode(key2));
        System.out.println(key1.hashCode());
        System.out.println(key2.hashCode());

        Map<String, Integer> map = new IdentityHashMap<>();
        // IdentityHashcode uses reference equality (==) instead of .equals()
        map.put(key1, 1); // key, 1
        map.put(key2, 2); // key, 2

        System.out.println("HashMap size: " + map.size()); // Output: 2
        System.out.println(map);
    }
}
