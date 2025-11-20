package codeexamples;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class VowelDemo {

    public static void main(String[] args) throws IOException {


        System.out.println("Enter the String with Vowels :  \n");

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();

        char [] chars = str.toCharArray();

        int count = 0;

        for(char c : chars){
            switch (c){
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    count++;
                    break;

            }
        }
        System.out.println("Number of vowels in the String :  "+count);

    }
}
