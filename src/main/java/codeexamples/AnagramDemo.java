package codeexamples;

import java.util.Arrays;

public class AnagramDemo {

    public static void main(String[] args) {
        String str1 = "java";
        String str2 = "avaj";

        System.out.println("Are both Strings are anagrams? "+  anagramCheck(str1,str2));
    }

    public static boolean anagramCheck(String str1, String str2) {
            char [] charArrayString1 = str1.toCharArray();
            char [] charArrayString2 = str2.toCharArray();
            Arrays.sort(charArrayString1);
            Arrays.sort(charArrayString2);

        return Arrays.equals(charArrayString1, charArrayString2);
    }
}
