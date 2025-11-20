package conditionaloperator;

public class OperatorPrecedence {
    public static void main(String[] args) {
        int result = 10 + 2 * 4;  // multiplication has a precedence
        System.out.println(result);

        // things should be remember
        /*
        whenever you have eoperators with the same precedence
        then they are just evaluated from left to right.
         */
        result = 10 / 5 * 2;
        System.out.println(result);

        System.out.println(16 / 2 / 2);
        //  System.out.println(10 <= 20  <= 30);

        result = (10 + 2) * 4; //as now addition has a precedence as parentheses alter the order of operation.
        System.out.println(result);
        System.out.println(10 + (2 * 4));


        int x = 5;
        int y = 10;
        int z = ++x * y--;
        System.out.println(z);
        System.out.println(y); // decrement after being used earlier


    }
}
