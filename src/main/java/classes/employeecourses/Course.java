package classes.employeecourses;

import java.util.*;
import java.util.stream.*;

// Course class
class Course {
    private String courseId;
    private String courseName;
    private String category;
    
    public Course(String courseId, String courseName, String category) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.category = category;
    }
    
    // Getters
    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public String getCategory() { return category; }
    
    // Equals and HashCode for proper duplicate detection
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
    
    @Override
    public String toString() {
        return courseName + " (" + courseId + ")";
    }
}

// Employee class
class Employee {
    private String empId;
    private String name;
    private String department;
    private List<Course> courses;
    
    public Employee(String empId, String name, String department, List<Course> courses) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.courses = courses;
    }
    
    // Getters
    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public List<Course> getCourses() { return courses; }
    
    @Override
    public String toString() {
        return name + " (" + empId + ") - " + department;
    }
}