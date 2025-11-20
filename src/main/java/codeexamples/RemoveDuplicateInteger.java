package codeexamples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateInteger {
    public static void main(String[] args) {

        System.out.println("#############  tradtional way  ##############");

        List<Integer> integerList = Arrays.asList(1, 2, 2, 3, 4, 4, 5, 6, 6, 7, 8, 8, 9, 10);

        List<Integer> uniqueList = new ArrayList<>();
        for(Integer integer : integerList){
            if(!uniqueList.contains(integer)){
                uniqueList.add(integer);
            }
        }
        System.out.println("Unique List  : "+uniqueList);

        System.out.println("##############  Stream Api  #################");

        List<Integer> uniqueList1 = integerList
                .stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unique List  : "+uniqueList1);


    }
}
