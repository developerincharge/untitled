package codeexamples;

import java.util.*;
import java.util.stream.*;

public class RemoveDuplicatesWithStream {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 8, 9);
        List<Integer> list2 = Arrays.asList(1, 2, 7, 5, 4,  6, 10);
        
        System.out.println("List1: " + list1);
        System.out.println("List2: " + list2);
        
        // Combine and remove duplicates using Stream API
        List<Integer> result = Stream.concat(list1.stream(), list2.stream())
                                    .distinct()
                                    .collect(Collectors.toList());
        
        System.out.println("Combined without duplicates: " + result);
    }
}