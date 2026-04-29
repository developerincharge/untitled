package codeexamples;

import java.util.Scanner;

public class Fibonaaci {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number to generate Fibonacci series  : ");
        int num = input.nextInt();

        System.out.println("Generating Fibonacci series up to number : " + num );
              printFibonacciSeries(num);
      }
      public static void printFibonacciSeries(int num) {

          if(num < 0) return ;
          System.out.print("0 ");
          if (num == 0) return ;
          System.out.print("1 ");

         int first = 0, second = 1;

          while (first + second <= num) {
              int third = first + second;
              System.out.print(third + " ");
              first = second;
              second = third;
          }

      }
}
