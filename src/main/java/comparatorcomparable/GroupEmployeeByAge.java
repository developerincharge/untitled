package comparatorcomparable;

import oops.incapsulation.Employee1;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GroupEmployeeByAge {

    public static void main(String[] args) {

        List<Employee1> employees = Stream.of(
                new Employee1(1, "Farooq", 21,"BA", 10000),
                new Employee1(2, "Rifat", 21,"DEV" , 40000),
                new Employee1(3, "Syed", 55,"QA", 30000),
                new Employee1(4, "Mohammad", 42,"DEV", 80000),
                new Employee1(5, "Imtiaz", 21, "QA", 50000),
                new Employee1(6, "Hassan", 55, "BA", 25000),
                new Employee1(7, "Askari", 42, "QA", 45000),
                new Employee1(8, "Shazan", 39, "DEV", 65000),
                new Employee1(9, "Jundaib", 39, "IT", 50000),
                new Employee1(10, "Nargis", 42, "QA", 10000),
                new Employee1(11, "Rida", 42, "DEV", 15000),
                new Employee1(12, "Madiha", 42, "IT", 27000),
                new Employee1(13, "Batool", 29, "QA", 35000),
                new Employee1(14, "Fatima", 42, "BA", 60000),
                new Employee1(15, "Irtiza", 21, "QA", 90000),
                new Employee1(16, "Rizvi", 55, "DEV", 100000),
                new Employee1(17, "Haider", 21,"BA", 70000)).collect(Collectors.toList());

           // Group Employee By Age
        Map<Integer, List<Employee1>> map = employees.stream()
                .collect(Collectors.groupingBy(Employee1::getAge));

        for (Map.Entry<Integer, List<Employee1>> entry : map.entrySet()) {
            System.out.println("Age : " + entry.getKey() + " -> " + entry.getValue());


            Map<String, List<Employee1>> map1 = entry.getValue().stream().collect(Collectors.groupingBy(Employee1::getDept));
            for (Map.Entry<String, List<Employee1>> entry1 : map1.entrySet()) {
                System.out.println("Dept : " + entry1.getKey() + " -> " + entry1.getValue());
            }
        }
    }
}
