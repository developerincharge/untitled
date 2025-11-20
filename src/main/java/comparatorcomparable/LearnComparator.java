package comparatorcomparable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student{
    private String name;
    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }
}

public class LearnComparator {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student("Charlie", 3.5));
        students.add(new Student("Bob", 3.9));
        students.add(new Student("Alice", 3.5));
        students.add(new Student("Syed", 4.0));

        System.out.println("########## Sorting by gpa using Comparator compare()   ############");

        students.sort((a, b) -> {
              if(b.getGpa() - a.getGpa()  > 0){
                  return 1;
              }else if(b.getGpa() - a.getGpa()  < 0){
                  return -1;
              }else{
                  // Alice  Charlie
                return a.getName().compareTo(b.getName());
              }
        });

        for (Student student : students) {
            System.out.println("Student : "+student.getName()+" : "+ student.getGpa());
        }

        System.out.println("########## Sorting by name using Lambda(Java 8)   ############");

        Comparator<Student> studentNameComparator = Comparator.comparing(Student::getName);
        students.sort(studentNameComparator);
        for (Student student : students) {
            System.out.println("Student : "+student.getName()+" : "+ student.getGpa());
        }

    }
}
