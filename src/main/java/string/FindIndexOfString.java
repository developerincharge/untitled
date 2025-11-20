package string;

import java.util.Arrays;
import java.util.Scanner;

public class FindIndexOfString {

    public static void main(String[] args) {

        String[] words = {"Python", "Banana", "Javascript", "Elephant", "Java", "Orange", "Java", "Kiwi","C++"};
        //int[] words = {1,2,3,4,5,6,7,8,9,10};
        Arrays.sort(words);
        System.out.println(Arrays.toString(words));
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the word to Search: \n");
        String word = scanner.next();
        //int word = scanner.nextInt();
        int index = Arrays.binarySearch(words, word);

        if(index < 0){
            System.out.println(word + " is not present in the array");
        }else{
            System.out.println(word + " is present at index #: "+ index + "  in the array");
        }

    }
}
