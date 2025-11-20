package hashmap;

import classes.Cookie;

import java.util.HashMap;

public class HashMapMain {

    public static void main(String[] args) {

        Cookie cookieOne = new Cookie("Green");
        Cookie cookieTwo = new Cookie("Blue");

        cookieOne.setColor("Yellow");

        System.out.println(cookieOne.getColor());
        System.out.println(cookieTwo.getColor());


        HashMap<String, Integer> map1 = new HashMap<>();
        HashMap<String, Integer> map2 = new HashMap<>();


        map1.put("value", 11);
        map2 = map1;

        map1.put("value", 22);
        System.out.println(map1);
        System.out.println(map2);
    }
}
