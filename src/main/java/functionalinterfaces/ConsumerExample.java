package functionalinterfaces;

import data.Student;
import data.StudentDataBase;

import java.util.List;
import java.util.function.Consumer;

public class ConsumerExample {

    static Consumer<Student> c2 = (student) -> System.out.println(student);
    static Consumer<Student> c3 = (student) -> System.out.print(student.getName());
    static Consumer<Student> c4 = (student) -> System.out.println(student.getActivities());

   public static void printNames(){
       System.out.println("Print list of Students : ");
       List<Student> studentList  = StudentDataBase.getAllStudents();
       studentList.forEach(c2);
   }

   public static void printNameAndActivities(){
       System.out.println("PrintNameAndActivities : ");
       List<Student> studentList  = StudentDataBase.getAllStudents();
       studentList.forEach(c3.andThen(c4));
   }

    public static void printNameAndActivitiesUsingCondition(){

        List<Student> studentList  = StudentDataBase.getAllStudents();
        System.out.println("PrintNameAndActivitiesUsingCondition : ");
        studentList.forEach((student) -> {
            if(student.getGradeLevel() >= 3  && student.getGpa() >= 4 ){
                c3.andThen(c4).andThen(c2).accept(student);
            }
        });
    }


    public static void main(String[] args) {

        Consumer<String> c1 = (s) -> System.out.println(s.toUpperCase());
        c1.accept("Java8");

        printNames();
        printNameAndActivities();
        printNameAndActivitiesUsingCondition();
    }
}
