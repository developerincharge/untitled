package collections;

import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {
      LinkedList<Integer> linkedList = new LinkedList<>();


//        Node node1 = new Node();
//        Node node2 = new Node();

//        node1.value = 1;
//        node2.value = 2;
//        node1.next = node2;
//        node2.next = null;


        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
    }
}


class Node{
    public int value;
    public Node next;
}