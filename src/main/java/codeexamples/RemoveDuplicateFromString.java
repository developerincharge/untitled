package codeexamples;

import java.util.HashSet;

import java.util.Set;

public class RemoveDuplicateFromString {

    public static void main(String[] args) {

        String str = "Saandeep";

        System.out.println(removeDuplicate(str));
    }

    public static String removeDuplicate(String str) {

        Set<Character> set = new HashSet<>();
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < str.length(); i++) {
            Character s = str.charAt(i);  // str.charAt(0) -> extract each character `s` from string
            if (!set.contains(s)) {        // If 's' is not present in Hashset
                set.add(s);               // Add 's' to Hashset
                sb.append(s);             // Append 's' to result
            }
        }
        return sb.toString();

    }
}
