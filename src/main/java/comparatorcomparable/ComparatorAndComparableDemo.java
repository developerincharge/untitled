package comparatorcomparable;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparatorAndComparableDemo {

    public static void main(String[] args) {

        Employee e1 = new Employee(1, "Syed", 25);
        Employee e2 = new Employee(3, "Nargis", 21);
        Employee e3 = new Employee(4, "Shazan", 28);
        Employee e4 = new Employee(2, "Mohammad", 31);
        Employee e5 = new Employee(5, "Sabur", 18);

        System.out.println(e2.compareTo(e1));
        System.out.println(e2.compareTo(e3));

        List<Employee> employees = Arrays.asList(e1, e2, e3, e4, e5);
        Collections.sort(employees);

       // print(employees);
    }
    public static void print(List<Employee> employeeList) {
        for (Employee employee : employeeList) {
            System.out.println("Id: "+employee.getId() + "  Name: "+ employee.getName() +
                      "  Age : "+employee.getAge());

        }

    }
}
