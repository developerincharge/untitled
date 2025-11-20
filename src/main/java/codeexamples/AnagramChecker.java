package codeexamples;

import java.util.Arrays;


public class AnagramChecker {


    public static void main(String[] args) {

        String str1 = "listen";
        String str2 = "silent";

//        String str1 = "Triangle";
//        String str2 = "elgnairT";

        boolean isAnagram = areAnagrams(str1, str2);
        System.out.println("Are the words \"" + str1 + "\" and \"" + str2 + "\" anagrams? " + isAnagram);
        System.out.println(areAnagrams(str1, str2));

    }

    @SuppressWarnings({"checkstyle:Indentation", "checkstyle:MissingJavadocMethod"})
    public static boolean areAnagrams(String str1, String str2) {
        // Anagrams must have the same length
        if (str1.length() != str2.length()) {
            return false;
        }

        // Convert to character arrays
        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();

        Arrays.sort(chars1);  // Sort the char arrays
        Arrays.sort(chars2);  // Sort the char arrays

        return Arrays.equals(chars1, chars2);  // compare the char arrays

    }
}


