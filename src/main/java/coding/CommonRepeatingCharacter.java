package coding;

import java.util.HashSet;
import java.util.Set;

public class CommonRepeatingCharacter {
    public static void main(String[] args) {
        String s = "abcadghtabcghrt";
        findRepeatingCharacters(s);
    }

    private static void findRepeatingCharacters(String str) {
        Set<Character> seen = new HashSet<>();
        Set<Character> repeats = new HashSet<>();

        for (char c : str.toCharArray()) {
            if (!seen.add(c)) {  // if character was already in the set
                repeats.add(c);
            }
        }

        System.out.println("Repeating characters:");
        for (char c : repeats) {
            System.out.print(c + " ");
        }
    }
}