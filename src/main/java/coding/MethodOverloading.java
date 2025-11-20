package coding;


import java.io.BufferedReader;
import java.io.IOException;

public class MethodOverloading {

    public static void main(String[] args) {

        BufferedReader bf = new BufferedReader(new java.io.InputStreamReader(System.in));
        try{

             int x, y;

             System.out.println("Please enter your First value   :");
             x = Integer.parseInt(bf.readLine());
             y = Integer.parseInt(bf.readLine());

             Overloading overloading = new Overloading();
             System.out.println("The sum of the two numbers is : " + overloading.sum(x, y));

         } catch (IOException nfe) {

             System.out.println("Enter a valid number");
         }

    }


    public static class Overloading {
        public int sum(int num1, int num2) {
            return num1+ num2;
        }
    }


}
