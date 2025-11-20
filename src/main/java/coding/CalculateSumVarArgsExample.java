package coding;

public class CalculateSumVarArgsExample {

    public static void sum(String prefix, int... numbers) {
        int total = 0;
        for (int num : numbers) {

            System.out.println("Sum of " + prefix + "   "  +num + "   Total =  " + total );
            total += num;
        }

        System.out.println(prefix + "Total digits :  "+total);
    }

    public static void main(String[] args) {

          sum("Numbers are  ", 1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

    }
}
