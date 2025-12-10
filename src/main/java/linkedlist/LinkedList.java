package linkedlist;


public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    class Node {
        private int value;
        private Node next;

        Node(int value) {
            this.value = value;
        }
    }
    public LinkedList() {
        // Constructor for empty list
        head = null;
        tail = null;
        length = 0;
    }
    public LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    // Constructor that accepts multiple values
    public LinkedList(int... values) {
        if (values.length == 0) {
            return; // Empty list
        }

        // Initialize with first value
        Node newNode = new Node(values[0]);
        head = newNode;
        tail = newNode;
        length = 1;

        // Append remaining values
        for (int i = 1; i < values.length; i++) {
            append(values[i]);
        }
    }

    public void append(int value) {
        Node newNode = new Node(value);

        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        length++;
    }

    public void printList() {
        Node temp = head;          // Start at head (1)
        while (temp != null) {     // Loop through all nodes
            System.out.println(temp.value);  // Print current value
            temp = temp.next;      // Move to next node
        }
    }

// Option 1: Keep as is (printing methods)
    public void getHead() {
        if (head != null) {
            System.out.println("Head: " + head.value);
        } else {
            System.out.println("Head: null");
        }
    }

    // Option 2: Change to getters (return values)
//    public int getHeadValue() {
//        System.out.println("HeadValue: " + head.value);
//        return head != null ? head.value : null;
//    }

    public void getTail() {
        if (tail != null) {
            System.out.println("Tail: " + tail.value);
        } else {
            System.out.println("Tail: null");
        }
    }

    public void getLength() {
        System.out.println("Length: " + length);
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (length == 0) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        length++;
    }

    public Node removeLast() {
        if (length == 0) return null;

        Node temp = head;
        Node pre = head;

        while (temp.next != null) {
            pre = temp;
            temp = temp.next;
        }

        tail = pre;
        tail.next = null;
        length--;

        if (length == 0) {
            head = null;
            tail = null;
        }

        return temp;
    }
}