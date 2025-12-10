package servlets;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

   Scanner scanner = new Scanner(System.in);

   String correctUserName = "admin";
   String correctPassword = "1234";

        System.out.println("Please Enter - User Name");

        String userName  = scanner.nextLine();

        if (userName.equals(correctUserName)){
            System.out.println("Enter password");
            String password = scanner.nextLine();
            if(password.equals(correctPassword)){
                System.out.println("Login successful");
            }else{
                System.out.println("Incorrect password");
            }
        }else{
            System.out.println("Incorrect Username");
        }
        scanner.close();
        }
}
