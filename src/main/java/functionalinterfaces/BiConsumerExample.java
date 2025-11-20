package functionalinterfaces;
import data.Student;
import data.StudentDataBase;

import java.util.List;
import java.util.function.BiConsumer;

public class BiConsumerExample {


    public static void nameAndActivities(){

         BiConsumer<String, List<String>> nameandactivity = (name, activities) ->
                 System.out.println("Name : "+name + " and the Activities are : "+activities);

        List<Student> studentList = StudentDataBase.getAllStudents();

        studentList.forEach(student -> nameandactivity.accept(student.getName(), student.getActivities()));

    }

    public static void main(String[] args) {
        nameAndActivities();


        BiConsumer<String, String> biConsumer = (a, b)->{
            System.out.println( a+" "+ b);
        };
        biConsumer.accept("Syed", "Rizvi");

        BiConsumer<Integer, Integer> multiply = (a, b)->{
            System.out.println( "Multiplication : "+( a*b));
        };
       // multiply.accept(652, 984);

        BiConsumer<Integer, Integer> division = (a, b)->{
            System.out.println( "Division : "+( a/b));
        };
        // division.accept(55, 25);

        multiply.andThen(division).accept(10,5);


    }
}
