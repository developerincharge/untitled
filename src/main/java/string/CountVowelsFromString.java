package string;

public class CountVowelsFromString {

    public static int countVowels(String str) {
        // Handle null or empty input
        if (str == null || str.isEmpty()) {
            return 0;
        }

        // Define all vowels (both lowercase and uppercase)
        String vowels = "aeiouAEIOU";

        // Initialize a counter for vowels
        int count = 0;

        // Iterate through each character in the string
        for (char ch : str.toCharArray()) {
            // Check if the character is a vowel
            if (vowels.indexOf(ch) != -1) {
                count++;
            }
        }

        // Return the total count of vowels
        return count;

    }


    public static void main(String[] args) {

        System.out.println(countVowels("Hello World"));
    }



}
