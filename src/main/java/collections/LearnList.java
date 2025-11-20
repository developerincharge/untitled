package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class LearnList {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>();
       // List<Integer> list2 = new ArrayList<>();
        list1.add(40);
        list1.add(50);
        list1.add(20);
        list1.add(30);
        list1.add(10);
        list1.add(10);

        System.out.println(list1);
        System.out.println(list1.get(5));
        list1 .set(0, 5);
        System.out.println(list1);
        //list1.sort(Comparator.naturalOrder());
        //System.out.println(list1);
        list1.add(6, 60);
        System.out.println(list1);

        System.out.println(list1.lastIndexOf(50));
        System.out.println(list1.size());
        for(int i = 0; i< list1.size(); i++) {
            System.out.print(list1.get(i)+" ");
        }
        System.out.println();

        for(int lists : list1 ){
            System.out.print(lists+" ");
        }






//        list2.add(40);
//        list2.add(50);
//        list2.add(60);
//        list2.add(70);





//        System.out.println(list1);
//
//        //list1.addAll(list2);
//        //list1.removeAll(list2);
//
//        System.out.println(list1);
//        System.out.println(list2);
//
//        //list1.addAll(list2);
//        System.out.println(list1);

//       Object a[] = list1.toArray();
//       for(int i = 0; i < a.length; i++ ){
//           int temp =(Integer) a[i];
//           System.out.println(temp);
//       }






    }
}
