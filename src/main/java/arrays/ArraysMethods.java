package arrays;

import java.util.Scanner;

public class ArraysMethods {
    public static void main(String[] args) {

        int a[] = new int[] {5,4,3,2,1};
        printArray(a);
       int[] b = getValues();
       printArray(b);
       manipulateArray(a);
        printArray(a);


        int age[] = new int[5];
        age[0] = 5;
        age[1] = 2;
        age[2] = 9;
        age[3] = 4;
        age[4] = 8;
        for(int i = 0; i < age.length; i++){
            System.out.println("Age at index "+ i + " is : " + age[i]);
        }

        int marks[] = {98, 76,54,32,21};
        for(int i = 0; i < marks.length; i++) {
            System.out.println("Marks at index " + i + " is : " + marks[i]);
        }
    }

    private static void manipulateArray(int[] a) {

        a[1] = 100;
    }

    private static int[] getValues() {
        System.out.println("enter 5 Values");
        int[] temp = new int[5];
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < temp.length; i++){
            temp[i] = scanner.nextInt();
        }
        return temp;
    }

    private static void printArray(int[] b) {
        for(int i : b)
            System.out.println(i);
    }


}
