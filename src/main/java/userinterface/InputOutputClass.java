package userinterface;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class InputOutputClass {

    public static void main(String[] args) throws IOException {
        System.out.println("Enter your Name  : \n");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String name = br.readLine();
        System.out.println("Enter your Age  : \n");
        int age = Integer.parseInt(br.readLine());
        System.out.println("Enter your Salary  : \n");
        double salary = Double.parseDouble(br.readLine());
        System.out.println("Enter your Gender  : \n");
        String gender = br.readLine();
        System.out.println("Enter your Address  : \n");
        String address = br.readLine();
        System.out.println("Enter your Phone Number  : \n");
        long phoneNumber = Long.parseLong(br.readLine());
        System.out.println("Enter your Email  : \n");
        String email = br.readLine();

        System.out.println("Hello " + name);
        System.out.println("Your Age is " + age);
        System.out.println("Your Salary is " + salary);
        System.out.println("Your Gender is " + gender);
        System.out.println("Your Address is " + address);
        System.out.println("Your Phone Number is " + phoneNumber);
        System.out.println("Your Email is " + email);
        System.out.println("Thank You");

        br.close();
    }
}
