package conditionaloperator;

public class LogicalOperators {

    public static void main(String[] args) {

        /*
        Logical operators
        &&  ||  !=
        */

        boolean condition1 = true;
        boolean condition2 = true;

        int a = 10 , b = 20;
        boolean  varCondition1 = a < b;
        boolean  varCondition2 = a != b;

        System.out.println(true && true);
        System.out.println(condition1 && condition2);
        System.out.println("Example for && : "+(varCondition1 && varCondition2));
        System.out.println("Example for && : "  +((a < b) && (a == b)));
        System.out.println("Example for && : "  +((a > b) && (a != b)));
        System.out.println("Example for OR : "  +((a > b) || (a != b)));
        System.out.println("Example for OR : "  +((a < b) || (a != b)));
        System.out.println("Example for OR : "  +((a > b) || (a == b)));
        System.out.println("Example for NOT : "  +!(a > b));
        System.out.println("Example for NOT : "  +!(a < b));
        System.out.println("Example for NOT : "  +!(true));

    }
}
