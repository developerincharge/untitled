package coding;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CheckVowelsAndConstants {

    public static void main(String[] args) {

        System.out.print("Please enter a character: ");

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            char c = (char) br.read();
            String result = switch (Character.toLowerCase(c)) {
       
                case 'a', 'e', 'i', 'o', 'u' -> c + " is a vowel";
                default -> c + " is a consonant";
            };

            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
