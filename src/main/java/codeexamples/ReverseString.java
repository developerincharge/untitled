package codeexamples;


import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class ReverseString {


    public static void main(String[] args) {

        String str = "Welcome to Java World";

        // first method to reverse character in String
        // using split method of delimiter space
        // String[] words = input.split(" ") which returns String[]

        StringBuilder output = new StringBuilder();

        String[] words = str.split(" ");

        for(String word : words){
            StringBuilder revWord = new StringBuilder();
            // reverse word
            for( int i=word.length()-1; i >= 0; i--){
                revWord.append(word.charAt(i));
            }
            output.append(revWord).append(" ");
        }
        System.out.println("first method to reverse character in String ");
        System.out.println("Reversed String : "+output);

        System.out.println();

       // second method to reverse character in string
        // java 8
        System.out.println("second method to reverse character in string");
        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed String: " + reverse);

        System.out.println();
        // printing the third method
        System.out.println("third method to reverse character in string");
        String reversed = reverseString(str);
        System.out.println("Reversed String: " + reversed);
    }
    // third method to reverse character in string
    public static String reverseString(String str) {

        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.collectingAndThen(Collectors.toList(),
                        list -> {
                            Collections.reverse(list);
                            return list.stream();
                        }))
                .map(String::valueOf)
                .collect(Collectors.joining());
    }

}
