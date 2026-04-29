package coding;

import java.util.Scanner;

public class Lcm {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int first = input.nextInt();
        System.out.print("Enter the second number: ");
        int second = input.nextInt();

        int lcm = calculateLcm(first, second);
        System.out.println("The LCM of " + first + " and " + second +" is: " + lcm);
    }

    private static int calculateLcm(int first, int second) {
        int i = 1;
        while(true){
            int factor = first * i;
            if(factor % second == 0){

                return factor;
            }
            i++;
        }
    }
}
