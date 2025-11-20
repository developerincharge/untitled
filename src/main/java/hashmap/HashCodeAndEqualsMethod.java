package hashmap;

import java.util.HashMap;
import java.util.Objects;

public class HashCodeAndEqualsMethod {
    public static void main(String[] args) {

        HashMap<Person, String> map = new HashMap<>();
        Person p1 = new Person("Peter", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Peter", 1);

        map.put(p1, "Engineer"); // hashcode1 -> index
        map.put(p2, "Designer"); // hashcode2 -> index
        map.put(p3, "Manager");  // hashcode3 -> index (collision with p1) -> equals() -> true -> replace value

        System.out.println("HashMap Size: " + map.size()); // Expected: 2
        System.out.println("Value for p1: " + map.get(p1)); // Expected: Manager
        System.out.println("Value for p3: " + map.get(p3)); // Expected: Manager
        System.out.println("p1 and p3 are equal: " + p1.equals(p3)); // Expected: true
        System.out.println("Value for p1: " + p1); // Expected: Manager details

    }
}

class Person{
    private String name;
    private int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if (getClass() != obj.getClass()){
            return false;
        }
        Object o = obj;

        Person person = (Person) o;
        return getId() == person.getId() && Objects.equals(getName(), person.getName());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getName());
        result = 31 * result + getId();
        return result;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }
}

