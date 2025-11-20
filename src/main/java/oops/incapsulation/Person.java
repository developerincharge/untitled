package oops.incapsulation;

public class Person {

    private String name;
    private  int age;

    public static int count = 0;

    public static final String scientificName = "Home Sapiens";

    public Person(){
        count++;
    }

    boolean canBeChanged = false;

    public static String scientificName(String sapiens) {

        return " ";
    }
    // boolean canBeChanged = true;

    public void setAge(int age) {
        if(canBeChanged) {
            if (age > 0) {
                this.age = age;
            }
        }
    }

   // boolean canBeAccessed = true;
    boolean canBeAccessed = false;

    public int getAge() {
        if(canBeAccessed) return age;
        return -1;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
