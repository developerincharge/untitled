package string;

import java.sql.SQLOutput;
import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {

        // length()

        String s = "Hello, World!  ";  // has three extra spaces in string
                //  012345 678910
        System.out.println(s.length());

        // charAt()
        System.out.println(s.charAt(4));
        System.out.println(s.charAt(7));
        System.out.println(s.charAt(12));


        //substring()

        System.out.println(s.substring(7));
        System.out.println(s.substring(10));


        // indexOf()

        System.out.println(s.indexOf('o'));
        System.out.println(s.indexOf('W'));
        System.out.println(s.indexOf('w')); // will return -1  because w is not present in string
        System.out.println(s.indexOf('!'));
        System.out.println(s.indexOf('0'));
        System.out.println(s.indexOf('o', 5));  // will return index of first o after 5th index

        // replace()
        System.out.println(s);
        System.out.println(s.replace('o', 'a'));


        // replaceAll()
        System.out.println(s);
        System.out.println(s.replaceAll("World", "Java"));


        // replaceFirst()
        System.out.println(s);
        System.out.println(s.replaceFirst("H", "J"));

        // startsWith()

        System.out.println(s);
        System.out.println(s.startsWith("Hello"));
        System.out.println(s.startsWith("hello"));


        // endsWith()

        System.out.println(s);
        System.out.println(s.endsWith("?"));

        // contains()

        System.out.println(s);
        System.out.println(s.contains("World"));

        // trim()

        System.out.println(s.trim());

        // toLowerCase()

        System.out.println(s.toLowerCase());

        // toUpperCase()

        System.out.println(s.toUpperCase());

        // words()

        String[] words = s.split(" ");
        for(String word : words){
            System.out.println(word);
        }
        System.out.println(Arrays.toString(words));  // [Hello, World!]  splits into two parts

        for (String word : words) {
            System.out.print(Arrays.toString(word.toCharArray()));  // words into char array [H, e, l, l, o][W, o, r, l, d, !]
        }

    }
}
