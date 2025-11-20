package arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListDemo {
    public static void main(String[] args) {

        // "Copy on write" means whenever we modify the list,
        // a new copy of the list is created instead of modifying the existing list.
        // This ensures that other threads can continue to read the older list safely,
        // and the list is not being affected by the modifications of any write operation.

        // Read Operations: Fast and direct, since this happens on a stable list without
        // any interference from write operations.
        // Write Operations: A new copy of the list is created for every modification.
        // The reference to the list is then updated so that subsequent reads use this new list.
        // This is Slower, as they involve creating a new copy of the list in every write operation.


        List<String> shoppingList = new CopyOnWriteArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Eggs");
        shoppingList.add("Bread");

        System.out.println("Original Shopping List: " + shoppingList);

        for (String item : shoppingList) {
            System.out.println("Item: " + item);
            // Try to modify the list while iterating
            if (item.equals("Eggs")) {
                shoppingList.add("Butter"); // This will throw ConcurrentModificationException
                System.out.println("Added Butter wile reading.");
            }

        }
        System.out.println("Final updated Shopping List: " + shoppingList);



    }
}
