package classes.employeecourses;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static classes.employeecourses.CourseAnalysisUtils.*;

public class EmployeeCourseAnalyzer {
    public static void main(String[] args) {
        // Create sample courses
        Course java = new Course("C001", "Java Programming", "IT");
        Course python = new Course("C002", "Python Fundamentals", "IT");
        Course leadership = new Course("C003", "Leadership Skills", "HR");
        Course communication = new Course("C004", "Effective Communication", "HR");
        Course agile = new Course("C005", "Agile Methodology", "IT");
        Course excel = new Course("C006", "Advanced Excel", "Finance");
        
        // Create first list of employees
        List<Employee> list1 = Arrays.asList(
            new Employee("E001", "John Doe", "IT", Arrays.asList(java, python, agile)),
            new Employee("E002", "Jane Smith", "HR", Arrays.asList(leadership, communication)),
            new Employee("E003", "Mike Johnson", "Finance", Arrays.asList(excel, communication))
        );
        
        // Create second list of employees
        List<Employee> list2 = Arrays.asList(
            new Employee("E004", "Sarah Wilson", "IT", Arrays.asList(java, agile, python)),
            new Employee("E005", "David Brown", "HR", Arrays.asList(leadership, java)),
            new Employee("E006", "Lisa Davis", "Marketing", Arrays.asList(communication, excel))
        );
        
        System.out.println("=== EMPLOYEE COURSE DUPLICATE ANALYSIS ===\n");
        
        // Method 1: Find all duplicate courses across all employees
        findDuplicateCourses(list1, list2);
        
        // Method 2: Find courses taken by multiple employees
        findCoursesWithMultipleEmployees(list1, list2);
        
        // Method 3: Find department-wise duplicate courses
        findDepartmentDuplicateCourses(list1, list2);
        
        // Method 4: Find employees sharing same courses
        findEmployeesSharingCourses(list1, list2);

        // Find most popular courses
        findMostPopularCourses(list1, list2);

        // find employees with no common courses
        findEmployeesWithNoCommonCourses(list1, list2);

        // Find courses unique to each department
        findDepartmentUniqueCourses(list1, list2);


    }
    
    // Method 1: Find all duplicate courses across all employees
    public static void findDuplicateCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("1. ALL DUPLICATE COURSES ACROSS ALL EMPLOYEES:");
        
        // Combine all courses from all employees
        List<Course> allCourses = Stream.concat(list1.stream(), list2.stream())
                                      .flatMap(emp -> emp.getCourses().stream())
                                      .collect(Collectors.toList());
        
        // Find duplicates by counting occurrences
        Map<Course, Long> courseCount = allCourses.stream()
                                                 .collect(Collectors.groupingBy(
                                                     course -> course, 
                                                     Collectors.counting()
                                                 ));
        
        // Filter courses that appear more than once
        List<Course> duplicateCourses = courseCount.entrySet().stream()
                                                  .filter(entry -> entry.getValue() > 1)
                                                  .map(Map.Entry::getKey)
                                                  .toList();
        
        System.out.println("Duplicate courses: " + duplicateCourses);
        System.out.println();
    }
    
    // Method 2: Find courses taken by multiple employees with count
    public static void findCoursesWithMultipleEmployees(List<Employee> list1, List<Employee> list2) {
        System.out.println("2. COURSES TAKEN BY MULTIPLE EMPLOYEES:");
        
        // Create map of course to employees who took it
        Map<Course, List<String>> courseToEmployees = Stream.concat(list1.stream(), list2.stream())
                                                           .flatMap(emp -> 
                                                               emp.getCourses().stream()
                                                                  .map(course -> new AbstractMap.SimpleEntry<>(course, emp.getName()))
                                                           )
                                                           .collect(Collectors.groupingBy(
                                                               Map.Entry::getKey,
                                                               Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                                                           ));
        
        // Filter courses with multiple employees and display with count
        courseToEmployees.entrySet().stream()
                        .filter(entry -> entry.getValue().size() > 1)
                        .sorted((e1, e2) -> Integer.compare(e2.getValue().size(), e1.getValue().size()))
                        .forEach(entry -> {
                            Course course = entry.getKey();
                            List<String> employees = entry.getValue();
                            System.out.println(course + " - Taken by " + employees.size() + " employees: " + employees);
                        });
        System.out.println();
    }
    
    // Method 3: Find department-wise duplicate courses
    public static void findDepartmentDuplicateCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("3. DEPARTMENT-WISE DUPLICATE COURSES:");
        
        // Group courses by department and find duplicates within each department
        Map<String, List<Course>> departmentCourses = Stream.concat(list1.stream(), list2.stream())
                                                           .flatMap(emp -> 
                                                               emp.getCourses().stream()
                                                                  .map(course -> new AbstractMap.SimpleEntry<>(emp.getDepartment(), course))
                                                           )
                                                           .collect(Collectors.groupingBy(
                                                               Map.Entry::getKey,
                                                               Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                                                           ));
        
        // Find duplicates within each department
        departmentCourses.forEach((dept, courses) -> {
            Map<Course, Long> deptCourseCount = courses.stream()
                                                      .collect(Collectors.groupingBy(
                                                          course -> course, 
                                                          Collectors.counting()
                                                      ));
            
            List<Course> deptDuplicates = deptCourseCount.entrySet().stream()
                                                        .filter(entry -> entry.getValue() > 1)
                                                        .map(Map.Entry::getKey)
                                                        .collect(Collectors.toList());
            
            if (!deptDuplicates.isEmpty()) {
                System.out.println(dept + " department duplicates: " + deptDuplicates);
            }
        });
        System.out.println();
    }
    
    // Method 4: Find employees sharing same courses
    public static void findEmployeesSharingCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("4. EMPLOYEES SHARING COURSES:");
        
        List<Employee> allEmployees = Stream.concat(list1.stream(), list2.stream())
                                          .collect(Collectors.toList());
        
        // Compare each employee pair
        for (int i = 0; i < allEmployees.size(); i++) {
            for (int j = i + 1; j < allEmployees.size(); j++) {
                Employee emp1 = allEmployees.get(i);
                Employee emp2 = allEmployees.get(j);
                
                // Find common courses
                List<Course> commonCourses = emp1.getCourses().stream()
                                                .filter(emp2.getCourses()::contains)
                                                .collect(Collectors.toList());
                
                if (!commonCourses.isEmpty()) {
                    System.out.println(emp1.getName() + " and " + emp2.getName() + 
                                     " share " + commonCourses.size() + " course(s): " + commonCourses);
                }
            }
        }
    }
}