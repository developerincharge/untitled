package coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LengthOfLongestString {

    public static void main(String[] strings) {

        //String[] strings = {"Apple", "Banana", "Cherry", "Elderberry", "Fig", "Grape", "Honeydew", "Iceberg", "Kiwi"};
        fetchLongestString(strings);

    }

    private static void fetchLongestString(String[] strings) {

//        Arrays.stream(strings).mapToInt(string -> string.length()).max().ifPresent(System.out::println);
//        Arrays.stream(strings).mapToInt(String::length).max().ifPresent(System.out::println);
//       int maxLength =  Arrays.stream(strings).mapToInt(String::length).max().orElse(0);
//        System.out.println("Length of Longest string:  "+maxLength);


        List<String> names = List.of("Apple", "Banana", "Cherry", "Elderberry", "Fig", "Grape", "Honeydew", "Iceberg", "Kiwi");
        List<String> resultList = new ArrayList<>();

        names.forEach((name)->{
            String newValue = addNameLengthTransform(name);
            resultList.add(newValue);
        });
        System.out.println(resultList);
    }
    private static String addNameLengthTransform(String name) {

        return name.length()+" - "+name ;
    }

}
