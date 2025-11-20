package codeexamples;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.stream.Collectors;

public class CountWordsDemo {



    public static void main(String[] args) throws IOException {

//        System.out.println("Please Enter the String to count the words: \n");
//
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        String s = br.readLine();
       // long count = countNumberOfWords(s);

     //   System.out.println("Number of words in a string : " + count);

        // calling another java8 method
        String s = "This is Hello Java World";
        countWords(s);

        // Another method using java 8
        //   count the words in an array
       System.out.println("####### count of words using stream api #######");
        long countOfWords  = Arrays.stream(s.split("\\s+")).count();
        System.out.println("Count of words in a string : "  +countOfWords);

        System.out.println("### java 8 method ###");
        //  8th method
        String result = String.join(", ", s.split("\\s+"));
        System.out.println(result +"  ===> count of words are ==> : " + countOfWords);



    }


/*    private static Integer countNumberOfWords(String s) {

        int count = 0;
        if(s.charAt(0) != ' '){
            count++;
        }
        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == ' ' && s.charAt(i+1) != ' '){
                count++;
            }
        }
        return count;
    }*/


    public static void countWords(String s) {
        System.out.println("###### Number count of element in a string #######");
        for (String word : s.strip().split(" ")) {
            System.out.println(word + " => " + word.length());
        }
    }


}
