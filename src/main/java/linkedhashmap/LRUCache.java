package linkedhashmap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {

    private int capacity;
    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {


        LRUCache<String, Integer> lruCache = new LRUCache<>(3);
        lruCache.put("Alice", 89);
        lruCache.put("B0b",89);
        lruCache.put("Rizvi", 91);
        lruCache.put("Imtiaz", 89);
        System.out.println(lruCache);
        lruCache.get("B0b");
        //System.out.println(lruCache);
        lruCache.put("Syed", 95);
        System.out.println(lruCache);
    }
}
