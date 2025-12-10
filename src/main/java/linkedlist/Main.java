package linkedlist;

public class Main {

    public static void main(String[] args) {

        // Option A: Using varargs constructor
      //  LinkedList myLinkedList = new LinkedList(1, 2, 3, 4);
      //  LinkedList myLinkedList = new LinkedList();

        LinkedList myLinkedList = new LinkedList(1);
        myLinkedList.append(2);
        myLinkedList.append(3);
        myLinkedList.append(4);

       // myLinkedList.getHeadValue();
        myLinkedList.getHead();
        myLinkedList.getTail();
        myLinkedList.getLength();

        myLinkedList.printList();
    }
}
