package codeexamples;

public class PalinDrome {
    public static void main(String[] args) {

        String[] str = {"abcba"};

        System.out.println(checkAllPalindromes(str));



    }

    public static boolean checkAllPalindromes(String[] arr) {
        for (String str : arr) {
            if (!isPalindrome(str)) {
                return false;
            }
        }
        return true;
    }


        public static String reverseWord(String str) {
            return new StringBuilder(str).reverse().toString();
        }

       public static boolean isPalindrome(String str) {
        return str.equals(reverseWord(str));
       }




}
