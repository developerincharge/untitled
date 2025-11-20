package coding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountOfStringElement {

    public static void main(String[] args) {

        List<String> names = List.of("Apple", "Banana", "Cherry", "Elderberry", "Fig", "Grape", "Honeydew", "Iceberg", "Kiwi");
     
        long count = Arrays.stream(names.toArray(String[]::new)).filter(name -> name.length() > 5).count();
        
        List<String> resultList = new ArrayList<>();

        names.forEach((name)->{
            String newValue = addNameLengthTransform(name);
            resultList.add(newValue);
        });
        System.out.println(resultList);

    }

    private static String addNameLengthTransform(String name) {
        return name.length()+" ==> "+name ;
    }
}
