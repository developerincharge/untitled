package collections;


import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;


class Student{
    public float marks;
    int rollNo;
    String name;

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if(this ==o ) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return rollNo == student.rollNo;
    }


    @Override
    public int hashCode() {
        int result = rollNo;
        result = 31 * result + Objects.hashCode(rollNo);
        return result;
    }
}


public class LearnLinkedHashSet {

    public static void main(String[] args) {

        Set<Student> set = new HashSet<>();

        Student s1 = new Student(1, "Anuj");
        Student s2 = new Student(2, "Rohit");
        Student s3 = new Student(3, "Rakesh");
        Student s4 = new Student(4, "Syed");

        System.out.println(s1.equals(s4));

        set.add(new Student(1, "Anuj"));
        set.add(new Student(2, "Rohit"));
        set.add(new Student(3, "Rakesh"));
        set.add(new Student(4, "Syed"));


        System.out.println(set);

    }
}
