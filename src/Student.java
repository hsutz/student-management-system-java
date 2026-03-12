public class Student {
    private final int studentId;
    private final String firstName;
    private final String lastName;
    private double gpa;
    private boolean isEnrolled = true;

    public Student(int studentId, String firstName, String lastName, double gpa) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
    }

    // Getter methods
    public int getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean getIsEnrolled() {
        return isEnrolled;
    }

    // Setter methods

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setIsEnrolled(boolean isEnrolled) {
        this.isEnrolled = isEnrolled;
    }

    public String getStudentFullName () {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "[ID: " + studentId + "] Name: " + getStudentFullName() + " | GPA: " + gpa + " | Enrolled: " + isEnrolled;
    }
}
