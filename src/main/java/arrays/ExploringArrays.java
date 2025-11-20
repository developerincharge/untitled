package arrays;

import java.util.Scanner;

public class ExploringArrays {
    public static void main(String[] args) {

/*        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Number of Employees : \n");
        int num = scanner.nextInt();
        int companyEmployees[] = new int[num];
        System.out.println(companyEmployees.length);*/

        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        a[1] = 500;
        for(int i = 0; i < a.length; i++){
            System.out.println("Value of a["+i+"] is : "+a[i]);
        }

        int[] b = a;
        b[2] = 1000;
        for(int i = 0; i < b.length; i++){
            System.out.println("Value of b["+i+"] is : "+b[i]);
        }

        int num = a[1];
        System.out.println("Value of num at \"a[1]\":"+"\""+num+ "\"");

    }
}
