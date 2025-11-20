package functionalinterfaces;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class UnaryOperatorExample {

    static UnaryOperator<String> unaryOperator = (s) -> s.concat(" Learn Java 21");

    public static void main(String[] args) {

        System.out.println(" "+unaryOperator.apply("Today"));


    }
}
