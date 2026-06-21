// Main class contains the main() method
// Program execution starts from the main() method
public class Main {

    // Main method is the entry point of the Java program
    public static void main(String[] args) {

        // Creating Student object for Anmol
        Student student1 = new Student(101, "Anmol", 9.2);

        // Creating Student object for Charan
        Student student2 = new Student(102, "Charan", 8.8);

        // Creating Student object for Samir
        Student student3 = new Student(103, "Samir", 9.0);

        // Creating Student object for Ranjeeth
        Student student4 = new Student(104, "Ranjeeth", 8.7);

        // Displaying details of Student 1
        System.out.println("===== Student 1 Details =====");
        student1.displayStudentDetails();

        System.out.println();

        // Displaying details of Student 2
        System.out.println("===== Student 2 Details =====");
        student2.displayStudentDetails();

        System.out.println();

        // Displaying details of Student 3
        System.out.println("===== Student 3 Details =====");

        student3.displayStudentDetails();

        System.out.println();

        // Displaying details of Student 4
        System.out.println("===== Student 4 Details =====");
        student4.displayStudentDetails();
    }
}