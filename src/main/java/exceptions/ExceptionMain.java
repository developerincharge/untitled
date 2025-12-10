package exceptions;


import java.util.Arrays;

public class ExceptionMain {

    public static void main(String[] args) {


        int[] a = new int[5];

        try {
            int result = 5 / 0;
            System.out.println(a[8]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Tried to access index out of bound element");
            System.out.println(e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println(Arrays.toString(e.getStackTrace()));
            System.out.println(e.getMessage());
            System.out.println(e.toString());
        }
        System.out.println("Hurray Code works !!");
     }

//        int[] a = new int[5];
//        System.out.println("Hello Java");
//
//        try {
//            int result = 5 / 0;
//            System.out.println(a[8]);
//        } catch (ArrayIndexOutOfBoundsException | ArithmeticException
//                 | NullPointerException e) {
//            System.out.println("Handling the Exception");
//        }
//        System.out.println("Hurray Code works !!");
//    }

}
