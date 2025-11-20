package collections;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListTest {

    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.addFirst(5); // Adding element at the beginning
        linkedList.add(1, 15); // Adding element at index 1
        linkedList.add(3, 25); // Adding element at index 2
        System.out.println("LinkedList: " + linkedList);
        linkedList.sort((a,b) -> a - b); // Sorting the LinkedList
        System.out.println("Sorted LinkedList: " + linkedList);
        linkedList.get(4); // Accessing element at index 4
        System.out.println("Element at index 4: " + linkedList.get(4));
        linkedList.addLast(35); // Adding element at the end
        System.out.println("After adding 35 at the end: " + linkedList);
        linkedList.remove(2); // Removing element at index 2
        System.out.println("After removing element at index 2: " + linkedList);
        linkedList.removeFirst();
        System.out.println("After removing first element: " + linkedList);
        linkedList.removeLast();
        System.out.println("After removing last element: " + linkedList);
        linkedList.removeIf(x -> x % 2 == 0); // Removing even numbers
        System.out.println("After removing even numbers: " + linkedList);
        linkedList.removeAll(linkedList);
        System.out.println("After removing all elements: " + linkedList);


    LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat", "Dog", "Elephant"));
    LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Dog", "Lion"));
    animals.removeAll(animalsToRemove);
    System.out.println("After removing specified animals: " + animals);


    }
}
