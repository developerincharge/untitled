package collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListCapacity {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(0, 1);
        System.out.println(list);

       // List.of(1, 2, 3, 4, 5).forEach(System.out::print);
        List<Integer> list1 = List.of(5, 6, 7, 8, 9, 10);
        list.addAll(list1);
        System.out.println(list);
        // to remove int 9, actually it removed index position not element
       // list.remove(9);
        // have to use Wrapper to convert to object
        list.remove(Integer.valueOf(9)); // 9 is object
        System.out.println(list);
    }
}
