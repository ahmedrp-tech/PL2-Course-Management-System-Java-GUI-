import java.util.HashMap;
import java.util.HashSet;

public class Course {
    private String name;
    private String instructor;
    private String branch;
    private HashSet<String> enrolledStudents;
    private HashMap<String, Double> studentGrades;

    public Course(String name, String instructor, String branch) {
        this.name = name;
        this.instructor = instructor;
        this.branch = branch;
        this.enrolledStudents = new HashSet<>();
        this.studentGrades = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public HashSet<String> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void addEnrolledStudent(String student) {
        enrolledStudents.add(student);
    }

    public HashMap<String, Double> getStudentGrades() {
        return studentGrades;
    }

    public void addGrade(String student, double grade) {
        if (enrolledStudents.contains(student) && grade >= 0 && grade <= 100) {
            studentGrades.put(student, grade);
        }
    }

    @Override
    public String toString() {
        return "Course: " + name + ", Instructor: " + instructor + ", Branch: " + branch;
    }
}