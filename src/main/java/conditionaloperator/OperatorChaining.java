package conditionaloperator;

public class OperatorChaining {
    public static void main(String[] args) {

        int result = 1 + 2 - 3 * 4 /2;


        /*
        x = 5  // valid in Python
           result = 0 < x < 10
         */
        // in Java same thing

        int x = 5;
        boolean b = 0 < x && x < 10;
        System.out.println(b);

        // compound assignments
        x = 5;
        x *= 3 + 2;
        System.out.println(x);

        // operator precedence

        int r = 1 + (2 * 3);
        System.out.println(r);
    }


}
