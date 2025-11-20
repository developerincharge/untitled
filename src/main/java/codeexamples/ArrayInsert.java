package codeexamples;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ArrayInsert {
    public static void main(String[] args) throws IOException {

        System.out.println("Enter the Elements \n");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

         int arr[] = new int[5];
         for(int i= 0; i < arr.length-1; i++) {
             arr[i] = Integer.parseInt(br.readLine());
         }
         System.out.println("Print the elements before insertion");
         for(int i= 0; i < arr.length; i++) {
             System.out.println(arr[i]);
         }

         System.out.println("Enter the location, where to insert the value");
         int location = Integer.parseInt(br.readLine());
         System.out.println("Enter the value where at location, where to insert");
         int value = Integer.parseInt(br.readLine());

         for(int i=arr.length-1; i>location; i--) {
             arr[i] = arr[i-1];
         }
             arr[location] = value;

          for(int i : arr){
            System.out.println(i);
        }
    }
}
