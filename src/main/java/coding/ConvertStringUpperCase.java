package coding;

import java.util.List;
import java.util.stream.Collectors;

public class ConvertStringUpperCase {
    public static void main(String[] args) {

        List<String> nameList = List.of("bob", "jamie", "jill", "rick", "rick");
        System.out.println("Names List toLowerCase : "+nameList);

        List<String> namesListUpperCase = nameList
                .parallelStream().distinct()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Names List toUpperCase : "+namesListUpperCase);
    }
}
