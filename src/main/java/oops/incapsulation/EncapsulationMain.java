package oops.incapsulation;

// The Main class to test encapsulated class "Employee"
public class EncapsulationMain {
    public static void main(String args[]) {
        // Objects to Employee class
        // First object - setting values using constructor
        Employee1 emp = new Employee1(1, "Robert",35, "EMP001", 75450.00);


        // Printing data
        System.out.println("Employee (Intial Values):");
        System.out.println(emp.getId() + " , " + emp.getName() + " , " + emp.getSalary());

        // Updating values using setter methods
        emp.setName("Riyan");
        emp.setId(2);
        emp.setSalary(90500.00);

        // Printing data
        System.out.println("Employee (Updated Values):");
        System.out.println(emp.getId() + " , " + emp.getName() + " , " + emp.getSalary());
    }
}

