package comparatorcomparable;

import java.util.ArrayList;

import java.util.List;


class Student1 implements  Comparable<Student1>{
    private String name;
    private double gpa;

    public Student1(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student1 o) {
        return Double.compare(o.getGpa(), this.getGpa());
    }
}

public class ComparableDemo {
    public static void main(String[] args) {

        List<Student1> students = new ArrayList<>();
        students.add(new Student1("Charlie", 3.5));
        students.add(new Student1("Bob", 3.9));
        students.add(new Student1("Alice", 3.5));
        students.add(new Student1("Syed", 4.0));

        students.sort(null); // Uses the compareTo method of Student1

        for (Student1 student : students) {
            System.out.println(student.getName() + " - " + student.getGpa());
        }

    }
}
