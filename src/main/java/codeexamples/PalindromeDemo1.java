package codeexamples;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.IntStream;

public class PalindromeDemo1 {

    public static void main(String[] args) {

        System.out.println("Enter the Elements \n");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int number = 0;
        try {
            number = Integer.parseInt(br.readLine());
            if(isPalindrome(number)){
                System.out.println("number ia a palindrome  : " + number);
            }else{
                System.out.println("number is not a palindrome  :" + number);
            }
        } catch (Exception e) {
            System.out.println("Invalid Input");
        }

    }

    public static boolean isPalindrome(int number) {

        String originalNumber = String.valueOf(number);

        // Reverse the string using IntStream
//        String reversed = IntStream.rangeClosed(1, originalNumber.length())
//                .mapToObj(i -> String.valueOf(originalNumber.charAt(originalNumber.length() - i)))
//                .collect(Collectors.joining());

        String reversed = IntStream.rangeClosed(1,originalNumber.length())
                .mapToObj(i -> originalNumber.charAt(originalNumber.length() - i))
                .collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString();

        // Return the comparison result directly
        return originalNumber.equals(reversed);
    }
}
