import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static void handleModifyStudent(StudentManager manager, Scanner scanner) {
        System.out.println("--- MODIFY STUDENT GPA/ENROLLMENT ---");
        try {
            System.out.print("Enter Student ID to modify: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Student student = manager.findStudent(id);

            if (student == null) {
                System.out.println("Student Not Found!");
                return;
            }

            System.out.println("Student Found: " + student.getStudentFullName() + " (Current GPA: " + String.format("%.2f", student.getGpa()) + ")");
            System.out.println("What would you like to modify?");
            System.out.println("1. Change GPA");
            System.out.println("2. Change Enrollment Status");
            System.out.print("Enter choice (1 or 2): ");

            int subChoice = scanner.nextInt();
            scanner.nextLine();

            switch (subChoice) {
                case 1:
                    System.out.print("Enter new GPA (double, 0.0 to 4.0): ");
                    double newGpa = scanner.nextDouble();
                    scanner.nextLine();
                    student.setGpa(newGpa); // Uses the setter from the Student class
                    System.out.println("GPA updated for " + student.getStudentFullName() + " to " + String.format("%.2f", student.getGpa()));
                    break;
                case 2:
                    System.out.print("Is the student currently enrolled? (true/false): ");
                    boolean newStatus = scanner.nextBoolean();
                    scanner.nextLine();
                    student.setIsEnrolled(newStatus); // Uses the setter from the Student class
                    System.out.println("Enrollment status updated for " + student.getStudentFullName() + " to " + newStatus);
                    break;
                default:
                    System.out.println("Invalid modification choice.");
            }

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format. Please ensure you enter the correct data type (number for ID/choice, true/false for status).");
            scanner.nextLine();
        }
    }

    private static void displayMenu() {
        System.out.println("\n==========================================");
        System.out.println("  STUDENT MANAGEMENT SYSTEM - Main Menu");
        System.out.println("==========================================");
        System.out.println("1. Add New Student");
        System.out.println("2. Remove Student by ID");
        System.out.println("3. Find Student by ID");
        System.out.println("4. Display All Students");
        System.out.println("5. Calculate Average GPA");
        System.out.println("6. Modify Student GPA/Enrollment");
        System.out.println("7. Exit");
        System.out.println("------------------------------");
    }

    // Method to handle user input for adding a student
    private static void handleAddNewStudent(StudentManager manager, Scanner scanner) {
        System.out.println("--- ADD STUDENT ---");
        try {
            System.out.print("Enter Student ID (int): ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter First Name: ");
            String fName = scanner.nextLine();

            System.out.print("Enter Last Name: ");
            String lName = scanner.nextLine();

            System.out.print("Enter GPA (double): ");
            double gpa = scanner.nextDouble();
            scanner.nextLine();

            // Basic check for ID uniqueness
            if (manager.findStudent(id) != null) {
                System.out.println("Error: Student with ID " + id + " already exists.");
                return;
            }

            Student newStudent = new Student(id, fName, lName, gpa);
            manager.addStudent(newStudent);

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input format. Please try again.");
            scanner.nextLine();
        }
    }

    // Method to handle removing a student
    private static void handleRemoveStudent(StudentManager manager, Scanner scanner) {
        System.out.println("--- REMOVE STUDENT ---");
        try {
            System.out.print("Enter Student ID to remove: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            manager.removeStudent(id);

        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. ID must be a number.");
            scanner.nextLine();
        }
    }

    // Method to handle finding a student
    private static void handleFindStudent(StudentManager manager, Scanner scanner) {
        System.out.println("--- FIND STUDENT ---");
        try {
            System.out.print("Enter Student ID to search: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Student student = manager.findStudent(id);
            if (student != null) {
                System.out.println("Student Found:");
//                System.out.println(student.toString());
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. ID must be a number.");
            scanner.nextLine();
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        manager.addStudent(new Student(101, "Alice", "Smith", 3.85));
        manager.addStudent(new Student(102, "Bob", "Johnson", 3.10));
        manager.addStudent(new Student(103, "Charlie", "Brown", 2.95));

        // The main menu loop
        while (choice != 7) {
            displayMenu();
            System.out.print("Enter your choice (1-7): ");

            // Input handling for the menu choice
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline

                switch (choice) {
                    case 1:
                        handleAddNewStudent(manager, scanner);
                        break;
                    case 2:
                        handleRemoveStudent(manager, scanner);
                        break;
                    case 3:
                        handleFindStudent(manager, scanner);
                        break;
                    case 4:
                        manager.printAllStudents();
                        break;
                    case 5:
                        manager.getAverageGpa();
                        break;
                    case 6:
                        System.out.println("--- MODIFY STUDENT (GPA/ENROLLMENT) ---");
                        handleModifyStudent(manager, scanner);
                        break;
                    case 7:
                        System.out.println("Exiting Student Management System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                choice = 0;
            }
        }

        scanner.close();
    }
}