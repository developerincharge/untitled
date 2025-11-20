package classes.employeecourses;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Additional analysis methods
class CourseAnalysisUtils {
    
    // Find most popular courses
    public static void findMostPopularCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("\n5. MOST POPULAR COURSES:");
        
        Map<Course, Long> coursePopularity = Stream.concat(list1.stream(), list2.stream())
                                                  .flatMap(emp -> emp.getCourses().stream())
                                                  .collect(Collectors.groupingBy(
                                                      course -> course,
                                                      Collectors.counting()
                                                  ));
        
        coursePopularity.entrySet().stream()
                       .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                       .limit(3)
                       .forEach(entry -> 
                           System.out.println(entry.getKey() + " - " + entry.getValue() + " employees")
                       );
    }
    
    // Find employees with no common courses
    public static void findEmployeesWithNoCommonCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("\n6. EMPLOYEES WITH NO COMMON COURSES:");
        
        List<Employee> allEmployees = Stream.concat(list1.stream(), list2.stream())
                                          .collect(Collectors.toList());
        
        for (int i = 0; i < allEmployees.size(); i++) {
            for (int j = i + 1; j < allEmployees.size(); j++) {
                Employee emp1 = allEmployees.get(i);
                Employee emp2 = allEmployees.get(j);
                
                boolean hasCommonCourses = emp1.getCourses().stream()
                                              .anyMatch(emp2.getCourses()::contains);
                
                if (!hasCommonCourses) {
                    System.out.println(emp1.getName() + " and " + emp2.getName() + " have no common courses");
                }
            }
        }
    }
    
    // Find courses unique to each department
    public static void findDepartmentUniqueCourses(List<Employee> list1, List<Employee> list2) {
        System.out.println("\n7. DEPARTMENT-UNIQUE COURSES:");
        
        Map<String, Set<Course>> departmentExclusiveCourses = new HashMap<>();
        
        // Get all courses by department
        Map<String, Set<Course>> departmentCourses = Stream.concat(list1.stream(), list2.stream())
                                                          .collect(Collectors.groupingBy(
                                                              Employee::getDepartment,
                                                              Collectors.flatMapping(
                                                                  emp -> emp.getCourses().stream(),
                                                                  Collectors.toSet()
                                                              )
                                                          ));
        
        // Find courses exclusive to each department
        departmentCourses.forEach((dept, courses) -> {
            Set<Course> exclusiveCourses = new HashSet<>(courses);
            
            departmentCourses.entrySet().stream()
                            .filter(entry -> !entry.getKey().equals(dept))
                            .forEach(entry -> exclusiveCourses.removeAll(entry.getValue()));
            
            if (!exclusiveCourses.isEmpty()) {
                System.out.println(dept + " exclusive courses: " + exclusiveCourses);
            }
        });
    }
}