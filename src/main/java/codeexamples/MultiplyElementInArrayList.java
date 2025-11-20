package codeexamples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MultiplyElementInArrayList {

    public static List<Integer> listOrder(List<Integer> inputList){
        // Multiply each element by 2 and store in the new list
        return inputList.parallelStream()
                .map(integer -> integer * 2)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println("############## Tradtional way #############");
        // Multiply each element by 2 and print the result
        for (int i = 0; i < list.size(); i++) {
            int multipliedValue = list.get(i) * 2; // Multiply each element by 2
            System.out.println("List of Element at index " + i + " multiplied by 2: " + multipliedValue);
        }

        System.out.println("############## Another way #############");

        // Create a new list to store the multiplied values
        List<Integer> multipliedList = new ArrayList<>();

        // Multiply each element by 2 and store in the new list
        for (int i = 0; i < list.size(); i++) {
            multipliedList.add(list.get(i) * 2);
        }

        // Print the new list
        System.out.println("Original List : " + list);
        System.out.println("Multiplied List: " + multipliedList);

        System.out.println("############## Parallel Stream  #############");

        List<Integer> inputList = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        System.out.println("inputList  : "+inputList);
        List<Integer> result  = listOrder(inputList);
        System.out.println("ListOrder  : "+result);

    }


}


