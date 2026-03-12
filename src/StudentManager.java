import java.util.ArrayList;

public class StudentManager {
    private final ArrayList<Student> studentList;

    public StudentManager() {
        this.studentList = new ArrayList<>();
    }

    public void addStudent(Student student) {
        studentList.add(student);
        System.out.println("Student " + student.getStudentFullName() + " (ID: " + student.getStudentId() + ") added successfully.");
    }

    public boolean removeStudent(int studentId) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getStudentId() == studentId) {
                String fullName = studentList.get(i).getStudentFullName();
                studentList.remove(i);
                System.out.println("Student " + fullName + " (ID: " + studentId + ") removed successfully.");
                return true;
            }
        }
        System.out.println("Student Not Found!");
        return false;
    }

    public Student findStudent(int studentId) {
        for (Student student : studentList) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public void printAllStudents() {
        System.out.println("==========================================");
        System.out.println("  CURRENT STUDENT LIST");
        System.out.println("==========================================");
        if (studentList.isEmpty()) {
            System.out.println("The student list is currently empty.");
        } else {
            for (Student student : studentList) {
                System.out.println(student.toString());
            }
        }
        System.out.println("-----------------------------");
        System.out.println("Total Students: " + studentList.size());
    }

    public double getAverageGpa() {
        if (studentList.isEmpty()) {
            return 0.0;
        }

        double totalGpa = 0.0;
        for (Student student : studentList) {
            totalGpa += student.getGpa();
        }

        double average = totalGpa / studentList.size();
        System.out.println("==========================================");
        System.out.printf("Average GPA of all students: %.2f\n", average);
        System.out.println("(Calculation: " + totalGpa + " / " + studentList.size() + " = " + String.format("%.2f", average) + ")");
        return average;
    }
}
