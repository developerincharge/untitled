package hashmap;

public class HashTest {
    public static void main(String[] args) {
        System.out.println("Hash Test");

        System.out.println(simpleHash("orange", 10)); // Example usage
    }
    public static int simpleHash(String key, int tableSize) {
        int hashVal = 0;
        for (int i = 0; i < key.length(); i++) {
            hashVal += key.charAt(i);
        }
        return hashVal % tableSize;
    }
}
