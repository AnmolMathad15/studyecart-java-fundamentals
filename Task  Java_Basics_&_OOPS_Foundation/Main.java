 // Main class contains the main() method
// Program execution starts from the main() method
public class Main {

    // Main method is the entry point of the Java program
    public static void main(String[] args) {

        // Creating Employee object for Anmol using the constructor
        // Values passed: employeeId, employeeName, salary, permanent status
        Employee emp1 = new Employee(101, "Anmol", 45000.0, false);

        // Creating Employee object for Charan
        Employee emp2 = new Employee(102, "Charan", 40000.0, true);

        // Creating Employee object for Samir
        Employee emp3 = new Employee(103, "Samir", 38000.0, false);

        // Creating Employee object for Ranjeeth
        Employee emp4 = new Employee(104, "Ranjeeth", 42000.0, true);

        // Printing a heading before displaying employee information
        System.out.println("===== Employee Details =====");

        // Calling displayEmployeeDetails() method for emp1 object
        emp1.displayEmployeeDetails();

        // Printing an empty line for better readability
        System.out.println();

        // Calling displayEmployeeDetails() method for emp2 object
        emp2.displayEmployeeDetails();

        // Printing an empty line
        System.out.println();

        // Calling displayEmployeeDetails() method for emp3 object
        emp3.displayEmployeeDetails();

        // Printing an empty line
        System.out.println();

        // Calling displayEmployeeDetails() method for emp4 object
        emp4.displayEmployeeDetails();

        // Updating Anmol's salary using setter method
        // This demonstrates encapsulation
        emp1.setSalary(50000.0);

        // Updating Charan's name using setter method
        emp2.setEmployeeName("Charan Kumar");

        // Printing heading for updated employee details
        System.out.println("\n===== Updated Employee Details =====");

        // Displaying updated details of Employee 1
        System.out.println("\nUpdated Details of Employee 1:");
        emp1.displayEmployeeDetails();

        // Printing an empty line
        System.out.println();

        // Displaying updated details of Employee 2
        System.out.println("Updated Details of Employee 2:");
        emp2.displayEmployeeDetails();
    }
}