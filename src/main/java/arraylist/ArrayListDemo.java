package arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ArrayListDemo {

    private static final int THRESHOLD = 5;

    public static void main(String[] args) {

        System.out.println("Welcome to the ArrayList Demo");
        // get the inputs
        List<Integer> nums = getInput();
        // sort()
        sort(nums);
        show(nums);

    }
    private static void show(List<Integer> nums) {
        for (int num : nums) {
        }
        System.out.print(nums + " ");
    }
    private static void sort(List<Integer> nums){
        Collections.sort(nums);
    }

    private static List<Integer> getInput() {

        Scanner sc = new Scanner(System.in);

        List<Integer> nums = new ArrayList<>();
        System.out.println("Enter 5  valid integers ranging (0 to 10)");
        while(nums.size() < THRESHOLD) {
            String s = sc.nextLine();
             if(!isValid(s))
                 continue;
            nums.add(Integer.valueOf(s));
        }
        sc.close();
        return nums;
    }

     private static  boolean isValid(String input) {
         try {
             Integer.parseInt(input);
         } catch (NumberFormatException e) {
             return false;
         }

         int num = Integer.parseInt(input);

         if (num < 0 || num > THRESHOLD) {
             System.out.println("Invalid Range !!");
             return false;
         }
         return true;
     }
}
