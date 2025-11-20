package string;


import java.util.List;

public class CountWordsDemo {


    public static void main(String[] args) {

        List<String> str = List.of("This is Hello World");

        //String str = "This is Hello World";
        countWords(str.toString());
    }

    private static void countWords(String str) {
        for(String word : str.strip().split("\\s+")){
            System.out.println(word + " => " + word.length());

        }
    }
}
