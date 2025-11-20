package collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class StackDemo {

    public static void main(String[] args) {
        // LIFO - Last In First Out - As Stack class extends Vector class
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);


        System.out.println("Popped element: " + stack.pop());
        System.out.println("Popped element: " + stack.pop());
        System.out.println("Stack after popping two elements: " + stack);
        System.out.println("Top element: " + stack.peek());
        System.out.println("Checking if bucket empty : " + stack.isEmpty());
        System.out.println("Size of elements in bucket: " + stack.size());
        System.out.println("Position of element 10 from top: " + stack.search(10));
        stack.add(25);
        System.out.println("Stack after adding element 25: " + stack);

        System.out.println("Position of element 10 from top: " + stack.search(10));

        // Using LinkedList as Stack
        LinkedList<Integer> linkeList = new LinkedList<>();
        linkeList.push(100);
        linkeList.push(200);
        linkeList.push(300);
        linkeList.addFirst(400); // similar to push
        linkeList.addLast(90); // add element at last
        System.out.println(linkeList.getLast()); // get last element

        System.out.println("LinkedList used as Stack: " + linkeList);
        linkeList.removeLast(); // remove last element
        System.out.println("LinkedList after removing last element: " + linkeList);

          // ArrayList as Stack
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.get(arrayList.size() - 1); //  same as Peek() in stack
        System.out.println("Used same as peek: " + arrayList);
        arrayList.remove(arrayList.size() - 1); // remove last element
        System.out.println("ArrayList after removing last element: " + arrayList);


    }
}
