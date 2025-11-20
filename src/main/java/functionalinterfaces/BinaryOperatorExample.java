package functionalinterfaces;

import java.util.Comparator;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

public class BinaryOperatorExample {

    static Comparator<Integer> comparator = (a, b)-> a.compareTo(b);

    public static void main(String[] args) {

        BinaryOperator<Integer>  binaryOperator = (a,b) -> a+b;

        System.out.println("Binary Operator Addition : "+binaryOperator.apply(3,4));

        BinaryOperator<Integer> maxBy = BinaryOperator.maxBy(comparator);
        System.out.println("Result of Maximum number is :  "+maxBy.apply(85,99));

        BinaryOperator<Integer> minBy = BinaryOperator.minBy(comparator);
        System.out.println("Result of Minimum number is :  "+minBy.apply(85,99));


    }
}
