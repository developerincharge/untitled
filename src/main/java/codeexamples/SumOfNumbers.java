package codeexamples;

import java.util.stream.IntStream;

public class SumOfNumbers {
    public static void main(String[] args) {

        System.out.println("########## tradional way  ###########");

        int sum = 0;
        for(int i = 0; i <= 100; i++){
            sum += i;
        }
        System.out.print("Sum of Numbers  : "+sum);

        System.out.println();
        System.out.println("############  Stream Api ############");

        int sum1 = IntStream.rangeClosed(0, 100)  // it splits the value
                .parallel()
                .sum();
        System.out.println("Sum of Numbers  : "+sum1);
    }


}
