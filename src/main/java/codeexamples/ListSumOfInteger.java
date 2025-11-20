package codeexamples;


import java.util.Arrays;
import java.util.List;


public class ListSumOfInteger {

    public static void main(String[] args) {

        List<Integer> sum = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Integer list = sum.stream()
                .reduce(1,(x,y)->x*y);
        System.out.println(list);

    }
}
