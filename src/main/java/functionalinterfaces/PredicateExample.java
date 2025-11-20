package functionalinterfaces;

import java.util.function.Predicate;

public class PredicateExample {

    static Predicate<Integer> n = (i)-> {return i%2 == 0;};
    static Predicate<Integer> n1 = (i)-> i%2 == 0;
    static Predicate<Integer> n2 = (i)-> i%5 ==0;


    public static void predicateAnd(){
        System.out.println("AND  "+n1.and(n2).test(10));
        System.out.println("AND  "+n1.and(n2).test(5));
    }

    public static void predicateOr(){
        System.out.println("OR  "+n1.or(n2).test(10));
        System.out.println("OR  "+n1.or(n2).test(8));
    }

    public static void predicateNegate(){
        System.out.println("Negate "+n1.or(n2).test(10));
        System.out.println("Negate "+n1.or(n2).test(9));
    }


    public static void main(String[] args) {

        predicateAnd();
        predicateOr();
        predicateNegate();

        System.out.println("Even " +n.test(3));


        System.out.println("Even " +n1.test(4));
    }
}
