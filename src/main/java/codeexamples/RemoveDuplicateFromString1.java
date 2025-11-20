package codeexamples;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicateFromString1 {


    public static void main(String[] args) {
        String str = "Javaa";
        System.out.println(removeDuplicate(str));
    }

    public static String removeDuplicate(String str) {
        var set = new LinkedHashSet<Character>();
        for (char ch : str.toCharArray()) {
            set.add(ch);
        }
        // Build the result string
        var result = new StringBuilder();
        set.forEach(result::append);
        return result.toString();
    }

}
