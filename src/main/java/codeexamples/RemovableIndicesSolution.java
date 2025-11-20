package codeexamples;

import java.util.ArrayList;
import java.util.List;

public class RemovableIndicesSolution {

    public static void main(String[] args) {
      String str1 = "aabbb";

        String str2 = "aabb";

        System.out.println(getRemovableIndices(str1, str2));
    }

    public static List<Integer> getRemovableIndices(String str1, String str2) {
        List<Integer> result = new ArrayList<>();
        int n1 = str1.length();
        int n2 = str2.length();
        
        if (n1 != n2 + 1) {
            result.add(-1);
            return result;
        }
        
        int i = 0, j = 0;
        int mismatchIndex = -1;
        
        while (i < n1 && j < n2) {
            if (str1.charAt(i) == str2.charAt(j)) {
                i++;
                j++;
            } else {
                if (mismatchIndex == -1) {
                    mismatchIndex = i;
                    i++;
                } else {
                    // More than one mismatch, not possible
                    result.add(-1);
                    return result;
                }
            }
        }
        // If we reached the end of str2 but str1 has one extra character
        if (mismatchIndex == -1) {
            mismatchIndex = n1 - 1;
        }
        // Check if the remaining characters match
        if (i == n1 - 1 && j == n2) {
            // The extra character is at the end
            mismatchIndex = n1 - 1;
        }
        // Now, check all positions in str1 where the character equals str1.charAt(mismatchIndex)
        char extraChar = str1.charAt(mismatchIndex);
        for (int k = 0; k < n1; k++) {
            if (str1.charAt(k) == extraChar) {
                // Check if removing this character makes str1 equal to str2
                String newStr = str1.substring(0, k) + str1.substring(k + 1);
                if (newStr.equals(str2)) {
                    result.add(k);
                }
            }
        }
        
        if (result.isEmpty()) {
            result.add(-1);
        } else {
            // Sort the result to ensure increasing order
            result.sort(Integer::compareTo);
        }
        
        return result;
    }
}