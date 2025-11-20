package loops;

import java.util.Scanner;

public class ForLoopIntroduction {

     // For loops are used to iterate over a range of values.

     // The general form of a for loop is:
    //    for (initialization; condition; increment/decrement) {
            // code to be executed / body of loop
    //    }



    public static void main(String[] args) {

        // For example:
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }

        System.out.println("##########################################");

        for (int i = 0; i <= 50; i += 1) {
            System.out.println(" " + i);
        }
        System.out.println("we are outside the loop");

        // Print multiplication table of a number entered by user

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to print table : ");
        int n = sc.nextInt();
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(n + " * " + i + " = " + (n * i));
//        }
        int sum = 0;
        for(int i = 0;  i <= n; i++) {
           sum +=  i;
        //    sum += 2 * i;

        }
        System.out.println(" Sum =  " + sum);

    }

}
