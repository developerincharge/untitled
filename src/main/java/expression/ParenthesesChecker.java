package expression;

import java.util.Stack;

public class ParenthesesChecker {

    public static boolean isBalanced(String expression){
        Stack<Character> stack = new Stack<>();
        for(char ch : expression.toCharArray()){
            // Push opening brackets
            if(ch == '(' || ch == '{' || ch =='['){
                stack.push(ch);
            }
            // For Closing brackets, check for matching opening
            else if (ch == ')' || ch == '}' || ch == ']'){
                if(stack.isEmpty())
                    return false;
                char top = stack.pop();
                if(!isMatching(top, ch))
                  return false;
            }
        }  // if stack is empty, expression is balanced
        return stack.isEmpty();
    }

    private static boolean isMatching(char open, char close){
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static void main(String[] args) {
        String expr1 = "{[()]}";
        String expr2 = "{[([)]}";
        String expr3 = "{(a + b) + c}";

        System.out.println(expr1 + " - " + isBalanced(expr1));
        System.out.println(expr2 + " - " + isBalanced(expr2));
        System.out.println(expr3 + " - " + isBalanced(expr3));
    }
}
