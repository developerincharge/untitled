package coding;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListByCity {

    public static void listByCity(List<Person> people, String city) {
        // Group people by their city
        Map<String, List<Person>> result = people.stream()
                .collect(Collectors.groupingBy(Person:: getCity));

        // Print the people from the specified city
        if (city != null && !city.isEmpty()) {
            List<Person> peopleInCity = result.getOrDefault(city, Collections.emptyList());
            System.out.println("People in " + city + ": " + peopleInCity);
        } else {
            System.out.println("Grouped by city: " + result);
        }
    }

    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("John", "New York"),
                new Person("Jane", "Chicago"),
                new Person("Mary", "Boston"),
                new Person("Peter", "New York")
        );

        // List people grouped by city
        listByCity(people, ""); // Prints the entire grouping

        // List people specifically in "New York"
        listByCity(people, "New York");
    }
}

class Person {
    private String name;
    private String city;

    public Person(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return name;
    }
}
