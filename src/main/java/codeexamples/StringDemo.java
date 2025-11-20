package codeexamples;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringDemo {

    public static void main(String[] args) {
        String str = "Hello World";

        String [] arr = {"ONE", "TWO", "THREE"};

        countWords(str);
        countWordsJava8(str);

        System.out.println("######### 1 method  ########");
         //  1st method
        Arrays.asList(arr).forEach(System.out::println);

        System.out.println("####### 2 method  ########");
         //  2nd method
        Arrays.stream(arr).forEach(System.out::println);

        System.out.println("######## 3 method  #######");
         //  3rd method
        Stream.of(arr).forEach(System.out::println);

        System.out.println("####### 4 method  ########");
         //  4th method
        Stream.of(arr).forEach(element -> System.out.println(element));

        System.out.println("####### 5 method  ########");
         //  5th method
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }

        System.out.println("####### 6 method  ########");
         //  6th method
          for(String element : arr){
              System.out.println(element);
          }

        System.out.println("### 7 method ###");
         //  7th method
        System.out.println(Arrays.toString(arr));

        System.out.println("### 8 method ###");
         //  8th method
        String result = Arrays.stream(arr).collect(Collectors.joining(", "));
        System.out.println(result);

        System.out.println("### 9 method ###");
         //  9th method
        String[] output = Arrays.stream(arr).toArray(String[]::new);
        System.out.println(Arrays.toString(output));


        System.out.println("### method ToUpperCase ####");

        Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());
        c1.accept("Java8");


    }

    public static void countWords (String str) {

        System.out.println("####### one way count each element #########");
        char[] ch = str.toCharArray();
        for( int i = 0; i < ch.length; i++){
            String s = "";
            while(i < ch.length && ch[i] != ' '){
                s += ch[i];
                i++;
            }
            if (s.length()> 0)
                System.out.println(s + " -> " + s.length());

        }

        //   count the words in an array
        System.out.println("##### count of words #####");
        long count  = Arrays.stream(str.split("\\s+")).count();
           System.out.println(count);



    }


    public static void countWordsJava8(String str) {
        System.out.println("###### another way count to each element #######");
        for (String word : str.strip().split("\\s+")) {
            System.out.println(word + " -> " + word.length());
        }
    }


    
}
