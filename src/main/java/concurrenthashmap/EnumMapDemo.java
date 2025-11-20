package concurrenthashmap;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {
    public static void main(String[] args) {
        // array of size same as enum constants
       // String[] dayDescriptions = new String[Day.values().length];
        // accessing enum ordinal to set description
        // no hashing function involved
        // ordinal is used to directly access the array index
        // faster than hashmap
        // memory efficient as it uses array internally

//        Map<Day, String> dayMap = Map.of(
//                Day.MONDAY, "First day of the week",
//                Day.WEDNESDAY, "Midweek day",
//                Day.FRIDAY, "Last working day"
//        );
//        dayMap.forEach((day, description) -> {
//            System.out.println(day + " : " + description);
//        });

        Map<Day, String> map = new EnumMap<>(Day.class);
        map.put(Day.TUESDAY, "Gym Class");
        map.put(Day.MONDAY, "Walking Day");
        map.put(Day.WEDNESDAY, "Swimming class");
        map.put(Day.FRIDAY, "Last working day");

        System.out.println("EnumMap contents:");
        System.out.println(Day.TUESDAY + ": " + map.get(Day.TUESDAY));
        System.out.println(Day.TUESDAY + ": " + Day.TUESDAY.ordinal());
        System.out.println(map.containsValue("Gym Class"));


//        Map<Day, String> dayMap = Map.copyOf(map);
//        dayMap.forEach((day, description) -> {
//            System.out.println(day + " : " + description);
//        });

    }
}
enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}
