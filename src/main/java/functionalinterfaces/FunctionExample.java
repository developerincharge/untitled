package functionalinterfaces;

import java.util.function.Function;

public class FunctionExample {

    static Function<String, String> function = (name) -> name.toUpperCase();
    static Function<String, String> addSomeString = (name) -> name.toUpperCase().concat(" Rizvi");

    public static void main(String[] args) {

        System.out.println("Result is  :  "+function.apply("imtiaz"));
        System.out.println("Result of andThen()  :  "+function.andThen(addSomeString).apply("imtiaz"));
        System.out.println("Result of compose()  :  "+function.compose(addSomeString).apply("imtiaz"));

    }
}
