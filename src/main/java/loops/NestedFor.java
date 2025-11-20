package loops;

public class NestedFor {
    public static void main(String[] args) {


      int n = 3;
      printPattern(3);

    }

    private static void printPattern(int n) {

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
