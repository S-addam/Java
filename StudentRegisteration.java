import java.util.Scanner;

// Student class
class Student {
    int rollNumber;
    String name;
    char gender;
    String dateOfBirth;
    String academicYear;
    String faculty;
    String studentClass;

    // Method to enter student details
    void register(Scanner input) {
        System.out.print("Enter Roll Number: ");
        rollNumber = Integer.parseInt(input.nextLine());

        System.out.print("Enter Name: ");
        name = input.nextLine();

        System.out.print("Enter Gender (M/F): ");
        gender = input.nextLine().charAt(0);

        System.out.print("Enter Date of Birth: ");
        dateOfBirth = input.nextLine();

        System.out.print("Enter Academic Year: ");
        academicYear = input.nextLine();

        System.out.print("Enter Faculty: ");
        faculty = input.nextLine();

        System.out.print("Enter Class: ");
        studentClass = input.nextLine();
    }

    // Method to display student details
    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Academic Year: " + academicYear);
        System.out.println("Faculty: " + faculty);
        System.out.println("Class: " + studentClass);
    }
}

// Main class
public class StudentRegistration {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students to register: ");
        int number = Integer.parseInt(input.nextLine());

        // Creating an array of students
        Student[] students = new Student[number];

        // Loop for student registration
        for (int i = 0; i < number; i++) {
            System.out.println("\nRegister Student " + (i + 1));

            students[i] = new Student();
            students[i].register(input);
        }

        // Display all registered students
        System.out.println("\n===== REGISTERED STUDENTS =====");

        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));
            students[i].display();
        }

        input.close();
    }
}