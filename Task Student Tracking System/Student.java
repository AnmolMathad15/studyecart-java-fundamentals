// Student class represents a student entity
public class Student {

    // Private variables to implement encapsulation
    private int studentId;
    private String name;
    private double grade;

    // Constructor initializes student details when an object is created
    public Student(int studentId, String name, double grade) {

        // 'this' keyword refers to the current object's variables
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    // Method to display student information
    public void displayStudentDetails() {

        System.out.println("Student ID : " + studentId);
        System.out.println("Student Name : " + name);
        System.out.println("Grade : " + grade);
    }
}