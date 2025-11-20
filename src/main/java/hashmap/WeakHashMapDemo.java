package hashmap;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {
    public static void main(String[] args) {
        // Implementation of WeakHashMap
        WeakHashMap<String, Image> imageCache = new WeakHashMap<>();
         loadCache(imageCache);

        System.out.println("Before nullifying references: " + imageCache);
        // Nullifying strong references
        System.gc(); // Suggesting JVM to run Garbage Collector

        simulateApplicationRunning();

        System.out.println("After application running:(some entries may be cleared) : " + imageCache);
    }

    private static void loadCache(Map<String, Image> imageCache) {
         String k1 = new String("img1");
         String k2 = new String("img2");
        imageCache.put(k1, new Image("Image1"));
        imageCache.put(k2, new Image("Image2"));
    }

    private static void simulateApplicationRunning() {
        System.out.println("Simulating application running...");
        try {
            Thread.sleep(10000); // Simulate some processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}

class Image{
    String name;

    public Image(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Image{" +
                "name='" + name + '\'' +
                '}';
    }
}