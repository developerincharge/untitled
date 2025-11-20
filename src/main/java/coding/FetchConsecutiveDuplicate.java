package coding;

import java.util.Arrays;

public class FetchConsecutiveDuplicate {

    public static void fetchConsecutiveDuplicate() {

        String[] strCon = {"abccd", "pqqrs", "abcde", "xxyyz"};

        boolean hasConsecutiveDuplicate = Arrays.stream(strCon)
                .anyMatch(s -> containsConsecutiveDuplicate(s)); // Check if any string contains consecutive duplicates
        System.out.println(hasConsecutiveDuplicate);

    }

    // Helper method to check for consecutive duplicates in a string
    public static boolean containsConsecutiveDuplicate(String s) {
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        String[] string = {"abccd", "pqqrs", "abcde", "xxyyz"};

        // Additional loop-based logic (if needed)
        for (String s : string) {
            boolean hasDuplicate = containsConsecutiveDuplicate(s);
            System.out.println("String: " + s + " | Has consecutive duplicate: " + hasDuplicate);
        }

        // Invoke the method to fetch consecutive duplicates
        fetchConsecutiveDuplicate();

      }
    }


