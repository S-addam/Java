import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students to register: ");
        int count = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");

            System.out.print("Enter Roll Number: ");
            int rollNumber = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Gender (M/F): ");
            char gender = scanner.next().charAt(0);
            scanner.nextLine(); // Consume leftover newline

            Student student = new Student();
            student.setRollNumber(rollNumber);
            student.setName(name);
            student.setGender(Character.toUpperCase(gender));

            students[i] = student;
        }

        // Save records to students.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
            System.out.println("\nRecords successfully saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // Read and display all registered users from students.txt
        System.out.println("\n=== Registered Students (from " + FILE_NAME + ") ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int index = 1;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int roll = Integer.parseInt(parts[0].trim());
                    String studentName = parts[1].trim();
                    char studentGender = parts[2].trim().charAt(0);

                    Student loadedStudent = new Student(roll, studentName, studentGender);
                    System.out.println(index + ". " + loadedStudent);
                    index++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }

        scanner.close();
    }
}