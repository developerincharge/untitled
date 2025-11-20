package string;

public class ConvertCharToString {
    public static void main(String[] args) {

        // Test cases
        System.out.println(ConvertCharToString.convertToString(new char[] {}) +"<== Output: \"\" ");
        System.out.println(ConvertCharToString.convertToString(new char[] {'a'}) +"<==  Output: \"a\" ");
        System.out.println(ConvertCharToString.convertToString(new char[] {'a', 'b', 'c', 'd'}) +" <== Output: \"abc\"");
        System.out.println(ConvertCharToString.convertToString(null)+ "<== Output: \"\"");
    }

    private static String convertToString(char[] chars) {
        if (chars == null) {
            return "";
        }
        return new String(chars);
    }

}
