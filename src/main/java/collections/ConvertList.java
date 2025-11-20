package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class StringLengthComparator implements Comparator<String> {

    @Override
    public int compare(String o1, String o2) {
        return o2.length() - o1.length();
    }
}

class MyComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2  - o1;
    }
}

public class ConvertList {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("banana",  "orange", "apple", "dates","kiwi", "strawberry", "blueberry");
        words.sort(new StringLengthComparator());
        System.out.println(words);
   //  s1    s2
   // "ok"  "bye"





        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(1);

        System.out.println(list);
        list.sort(null);

        Object[] array = list.toArray();
        System.out.println(array.length);
        Integer[] array1 = list.toArray(new Integer[0]);

       // array1.clone();
        System.out.println("Copy : "+Arrays.toString(array1));
        //
        // System.out.println(array1.length);
        System.out.println(Arrays.stream(array1).count());
        Arrays.stream(array1).sorted().forEach(s ->{
            System.out.print(" "+ s);
        });
        System.out.println();



        list.sort(new MyComparator());

        System.out.println(list);






    }
}
