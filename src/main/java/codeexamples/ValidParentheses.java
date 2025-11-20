package codeexamples;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class ValidParentheses {
    
    public static boolean isValid(String s) {
        // Use ArrayDeque as a stack
        Deque<Character> stack = new ArrayDeque<>();
        
        // Mapping of closing to opening brackets
        Map<Character, Character> bracketPairs = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
        );
        
        for (char c : s.toCharArray()) {
            if (bracketPairs.containsValue(c)) {
                // Push opening brackets onto the stack
                stack.push(c);
            } else if (bracketPairs.containsKey(c)) {
                // Check if stack is empty or top doesn't match
                if (stack.isEmpty() || stack.pop() != bracketPairs.get(c)) {
                    return false;
                }
            }
            // Ignore non-bracket characters if needed
        }
        
        // Stack must be empty if all brackets matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] testCases = {
            "()",         // true
            "()[]{}",     // true
            "(]",         // false
            "([)]",       // false
            "{[]}",       // true
            "((()))",     // true
            "((())",      // false
            ""            // true (edge case)
        };
        
        for (String test : testCases) {
            System.out.printf("\"%s\" is %s%n", test, isValid(test) ? "valid" : "invalid");
        }
    }
}