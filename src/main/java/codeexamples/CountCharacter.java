package codeexamples;

import java.util.ArrayList;
import java.util.List;

public class CountCharacter {

    public static void main(String[] args) {

      String str = "This is Hello Java World";
      countWords(str);

    }
    // Create a char array of the given String
    public static void countWords(String str){

        char[] ch = str.toCharArray();
        for( int i = 0; i < ch.length; i++){
            // Declare an String with empty value initialization
            StringBuilder s = new StringBuilder();
            // when the character is not a space
            while(i < ch.length && ch[i] != ' '){
                // count with the declared string
                s.append(ch[i]);
                i++;
            }
            // print the character and the count
            if(!s.isEmpty())
                System.out.println(s + " => " + s.length());
        }
    }


}
