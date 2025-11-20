package leetcode.big_o;

public class Main {

    public static void printItems(int a, int b){
        System.out.println("Printing  items");
        for (int i = 0; i < a; i++) {

            for (int j = 0; j < b; j++) {
                System.out.println(i + "  " +j);
            }
        }
    }

    public static void main(String[] args) {

        printItems(10, 10);

    }
}
