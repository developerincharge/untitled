package conditionaloperator;

public class TernaryOperators {

    public static void main(String[] args) {

        //  Types
        //  Unary ++  --
        //  Binary + - * /
        // Ternary  ?:

        /*
         boolean-expression ? true-expression : false-expression
        */

        int a = 40,  b = 20;
        //int max = Math.max(a, b);
        int max = (a > b) ? a : b;
        System.out.println("Value of max :  " +max);

        // nested

        max = (10 < 20) ? 40 : ((50 > 60) ? 90 : 100);
        System.out.println("Value of max :  " +max);

        max = (10 > 20) ? 40 : ((50 > 60) ? 90 : 100);
        System.out.println("Value of max :  " +max);

    }
}
