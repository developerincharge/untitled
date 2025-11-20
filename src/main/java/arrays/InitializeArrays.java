package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class InitializeArrays {
    public static void main(String[] args) {

        //  Initializing using assignment using subscript or index

        int[] a1 = new int[5];
           a1[0] = 10;
           a1[1] = 20;
           a1[2] = 30;
           a1[3] = 40;
           a1[4] = 50;

        //  Initializing in one statement during creation

        int[]a2 = new int[] {10,20,30,40,50};
        
        //  Initializing using Arrays.fill()

        int[] a3 = new int[5];
        Arrays.fill(a3,10);
        for(int i =0; i < a3.length; i++){
            System.out.println("Traditional : "+a3[i]);
        }
        for(int i : a3){
            System.out.println("Enhanced loop :"+i);
        }
        
        
        //  Initializing using for loop

        int[] a4 = new int[5];
        for(int i = 0; i < a4.length; i++){
            a4[i] = i*10;
        }
        for(int i = 0; i < a4.length; i++){
            System.out.println("Printing using for loop : "+a4[i]);
        }

        //  Initializing by taking input from user


        int[] a5 = new int[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter ten numbers : \n");
        for(int i = 0; i < a5.length; i++) {
             a5[i] = sc.nextInt();
        }

        for(int j : a5){
            System.out.println("User Entered : "+j);
        }
    }
}
