package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListMoreMethods {

    public static void main(String[] args) {

        List<String> fruits = List.of("Kiwi","Papaya", "Mango","Apple");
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
        List<String> smallList1 = fruits.subList(1 , 2);
        System.out.println(smallList1);
    }
}
