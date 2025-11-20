package collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class LearnLinkedList {
    public static void main(String[] args) {

        List<String> fruits = new LinkedList<>();
        fruits.add("Kiwi");
        fruits.add("Papaya");
        fruits.add("Mango");
        fruits.add("Apple");

        // first method
        for(int i = 0; i< fruits.size(); i++) {

            System.out.print(" "+fruits.get(i));
            System.out.println(" in Fruits List");
        }
        System.out.println();

        // second method (enhanced For loop)
        for(String fruit : fruits){
            System.out.println(fruit);
        }
        System.out.println();
        // Iterator
        Iterator<String> fl = fruits.iterator();
        while(fl.hasNext()){
            System.out.println("Iterator :"+fl.next());
        }
        System.out.println();

        // ListIterator
        Iterator<String> fl1 = fruits.listIterator();
        while(fl1.hasNext()){
            System.out.println("ListIterator :"+fl1.next());
        }

        // Sub List

        List<String> smallList = fruits.subList(1 , 4);
        System.out.println(smallList);
        List<String> smallList1 = fruits.subList(1 , 3);
        System.out.println(smallList1);
        List<String> smallList2 = fruits.subList(1 , 2);
        System.out.println(smallList2);
    }

}
