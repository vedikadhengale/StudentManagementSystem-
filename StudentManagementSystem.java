import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    int id;
    String name;
    int age;
    String course;
    String email;

    // Constructor
    Student(int id, String name, int age, String course, String email) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
        this.email = email;
    }
}

// Main class
public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Student
    static void addStudent() {

        System.out.println("\n--- Add Student ---");

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check duplicate ID
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        if (age <= 0 || age > 100) {
            System.out.println("Invalid age!");
            return;
        }

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        if (course.isEmpty()) {
            System.out.println("Course cannot be empty!");
            return;
        }

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        if (!email.contains("@")) {
            System.out.println("Invalid email!");
            return;
        }

        students.add(new Student(id, name, age, course, email));

        System.out.println("Student added successfully!");
    }

    // View Students
    static void viewStudents() {

        System.out.println("\n--- Student Records ---");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println(
            "-----------------------------------------------------------------------"
        );

        System.out.printf(
            "%-8s %-20s %-8s %-15s %-25s%n",
            "ID", "Name", "Age", "Course", "Email"
        );

        System.out.println(
            "-----------------------------------------------------------------------"
        );

        for (Student s : students) {

            System.out.printf(
                "%-8d %-20s %-8d %-15s %-25s%n",
                s.id, s.name, s.age, s.course, s.email
            );
        }

        System.out.println(
            "-----------------------------------------------------------------------"
        );
    }

    // Update Student
    static void updateStudent() {

        System.out.println("\n--- Update Student ---");

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {

            if (s.id == id) {

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                if (age <= 0 || age > 100) {
                    System.out.println("Invalid age!");
                    return;
                }

                System.out.print("Enter New Course: ");
                String course = sc.nextLine();

                System.out.print("Enter New Email: ");
                String email = sc.nextLine();

                if (!email.contains("@")) {
                    System.out.println("Invalid email!");
                    return;
                }

                s.name = name;
                s.age = age;
                s.course = course;
                s.email = email;

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Delete Student
    static void deleteStudent() {

        System.out.println("\n--- Delete Student ---");

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        for (Student s : students) {

            if (s.id == id) {

                students.remove(s);

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("==================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}