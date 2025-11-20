package coding;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class CommonCharacterInTwoStrings {


    public static void main(String[] args) {
        String s1 = "abcadgtabcghrt";
        String s2 = "xyzabcpqrstghr";
        findCommonCharacters(s1, s2);
    }

    public static void findCommonCharacters(String str1, String str2) {
        // Create a HashSet to store characters of the first string
        Set<Character> set1 = new HashSet<>();
        for (char c : str1.toCharArray()) {
            set1.add(c);
        }

        // Create another HashSet to store common characters
        Set<Character> commonChars = new LinkedHashSet<>();
        for (char c : str2.toCharArray()) {
            if (set1.contains(c)) {
                commonChars.add(c);
            }
        }

        // Print common characters
        System.out.println("Common characters:");
        for (char c : commonChars) {
            System.out.print(c + " ");
        }
    }
}
