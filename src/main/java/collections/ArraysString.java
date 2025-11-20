package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraysString {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        System.out.println(list.getClass().getName());

        List<String> list1 = Arrays.asList("Monday", "Tuesday", "Wednesday",  "Saturday", "Sunday");
        System.out.println(list1.getClass().getName());
        System.out.println(list1);
        list1.set(3,"Thursday");
        list1.set(4,"Friday");
        System.out.println(list1.get(4));
        System.out.println(list1);

        String[] list2 = list1.toArray(new String[4]);
        list2[3] = "Saturday";
        list2[4] = "Sunday";
        System.out.println(Arrays.toString(list2));

        String[] array = {"Apple","Banana", "Cherry"};
        List<String> list3 = Arrays.asList(array);
        // pass the list in constructor to add
        List<String> list4 = new ArrayList<>(list3);
        list4.add("Mango");
        list4.add("Kiwi");
        System.out.println(list4);
        boolean hasApple = list4.contains("Kiwi");
        System.out.println(hasApple);

        // Immutable List
//        List<Integer> list5 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
//        list5.set(9,11);

        List<Integer> list5 = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        list5.set(9, 11);
        System.out.println(list5);





    }
}
