// Employee class represents a real-world employee entity
public class Employee {

    // Private variables to implement encapsulation
    // These variables can only be accessed within this class
    private int employeeId;
    private String employeeName;
    private double salary;
    private boolean isPermanent;

    // Constructor initializes employee details when an object is created
    public Employee(int employeeId, String employeeName,
                    double salary, boolean isPermanent) {

        // 'this' keyword refers to the current object's variables
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.isPermanent = isPermanent;
    }

    // Getter method to retrieve employee ID
    public int getEmployeeId() {
        return employeeId;
    }

    // Setter method to update employee ID
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    // Getter method to retrieve employee name
    public String getEmployeeName() {
        return employeeName;
    }

    // Setter method to update employee name
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    // Getter method to retrieve salary
    public double getSalary() {
        return salary;
    }

    // Setter method to update salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Getter method to check whether the employee is permanent
    public boolean isPermanent() {
        return isPermanent;
    }

    // Setter method to update employee status
    public void setPermanent(boolean permanent) {
        isPermanent = permanent;
    }

    // Method to display all employee details
    public void displayEmployeeDetails() {

        System.out.println("Employee ID : " + employeeId);
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Salary : " + salary);
        System.out.println("Permanent Employee : " + isPermanent);
    }
}