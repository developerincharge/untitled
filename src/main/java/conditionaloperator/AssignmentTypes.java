package conditionaloperator;

public class AssignmentTypes {

    public static void main(String[] args) {

        // simple assignment

        int x = 10;
        int y = x;
        int x1 = 5 + 2;

        // Chained assignment

        int a , b, c, d;
        a = b = c = d = 200;
        System.out.println("a : " +a+ "  b : " +b);
        System.out.println("c : " +c+ "  d : " +d);

        // Compound assignment

        int a1 = 30;
        a1 += 20;
        System.out.println("a1 : " +a1);

       // Whenever you use compound assignments,
       // implicit type casting is automatically performed

        byte b1 = 10;
        b1 = (byte)(b1 +1);
        b1 += 30;
        System.out.println("b1 : " + b1);


    }
}
