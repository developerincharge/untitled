package collections;

import java.util.*;
import java.util.stream.Collectors;

public class LearnMaps {

    public static void main(String[] args) {

       // List<Integer> list = new ArrayList<>();
        Map<String, String> map = new HashMap<>();

        map.put("us","United States");
        map.put("pk","Pakistan");
        map.put("in","India");
        map.put("en","England");

        Set<Map.Entry<String, String>> entries = map.entrySet();
        for(Map.Entry<String, String> entry : entries){
            System.out.println(entry.getKey() +"  "+entry.getValue());
        }


        ArrayList<String> keys = new ArrayList<>(map.keySet());
        Collection<String> values = map.values();
        System.out.println(values);

        System.out.println(keys);



        //System.out.println(map.get("us"));
        //System.out.println(map.getOrDefault("en", "Others"));
        //System.out.println(map.containsValue("Pakistan"));









    }
}
