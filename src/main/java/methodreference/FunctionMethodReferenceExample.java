package methodreference;

import java.util.function.Function;

public class FunctionMethodReferenceExample {

    static Function<String, String> toUpperCaseLambda = (s) ->s.toUpperCase();
    static Function<String, String> toUpperCaseMethodReference = String::toUpperCase;


    public static void main(String[] args) {
         System.out.println(" To   Upper   case   Lambda : "+toUpperCaseLambda.apply("java8"));
         System.out.println("Upper case Method Reference : "+toUpperCaseMethodReference.apply("java8"));

    }
}
