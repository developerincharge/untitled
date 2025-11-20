package conditionaloperator;

public class LogicalExperiments {

    public static void main(String[] args) {

        // &&  ||  !

        // short circuiting
        int a = 10, b = 20;
        boolean result = (a>b) && (b<a);
        System.out.println("Result : "+result);
        boolean result1 = (a > b) && ((a = a + 10)>b);  // second expression is true but it only evaluates first expression
        System.out.println("Result1 : "+result1);
        System.out.println("Value of a : "+a);
        boolean result2 = (a < b) && ((a = a + 10)>b);  // first expression is true now it evaluates second expression
        System.out.println("Result2 : "+result2);
        System.out.println("Value of a : "+a);
        boolean result3 = ((true) && ((a = a + 10)>b));  // first expression is true now it evaluates second expression
        System.out.println("Result3 : "+result3);
        System.out.println("Value of a : "+a);


          // De Morgans Law

        boolean x = true;
        boolean y = false;

        System.out.println("!(x && y)   : " + !(x && y));
        System.out.println("(!x || !y)  : " + (!x || !y));
        System.out.println("(!x && !y)  : " + (!x && !y));
        System.out.println("!(x || y)   : " + !(x || y));

    }
}
