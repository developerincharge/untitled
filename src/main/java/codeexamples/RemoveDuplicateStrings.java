package codeexamples;

import java.util.*;
import java.util.stream.*;

public class RemoveDuplicateStrings {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Kiwi", "Cheery", "Banana", "Kiwi");
        
        System.out.println("Original list: " + fruits);
        
        // Remove duplicates (case-sensitive)
        List<String> result = fruits.stream()
                                   .distinct()
                                   .toList();
        
        System.out.println("Without duplicates (case-sensitive): " + result);
    }
}