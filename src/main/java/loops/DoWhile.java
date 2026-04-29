package loops;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
//        System.out.print("Enter a age value ");
//        int age = input.nextInt();
//        while(age < 0 || age > 100)
//        {
//            System.out.println("Please enter a valid age value");
//            age = input.nextInt();
//        }
//            System.out.println("Your age is " + age);
        int i = 1;
        while (i <= 50) {
            System.out.print(" " + i);
            i++;
        }
        System.out.println();

        for (int j = 1; j <= 50; j+=2) {
            System.out.print(" " + j);
        }
    }
}
