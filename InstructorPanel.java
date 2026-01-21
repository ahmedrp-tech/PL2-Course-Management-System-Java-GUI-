import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class InstructorPanel {
    public InstructorPanel(JFrame frame, ArrayList<Course> courses, User currentUser, Runnable logoutCallback) {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBackground(new Color(200, 220, 230));

        JLabel welcomeLabel = new JLabel("Welcome, Instructor " + currentUser.getUsername() + "!");
        panel.add(welcomeLabel);
        panel.add(new JLabel(""));

        JButton viewCoursesButton = new JButton("View My Courses");
        viewCoursesButton.addActionListener(e -> {
            StringBuilder coursesText = new StringBuilder();
            coursesText.append("=== My Courses ===\n");
            boolean hasCourses = false;
            for (Course course : courses) {
                if (course.getInstructor().equals(currentUser.getUsername())) {
                    coursesText.append("Course: ").append(course.getName())
                            .append(", Branch: ").append(course.getBranch())
                            .append("\nEnrolled Students: ").append(course.getEnrolledStudents().isEmpty() ? "None" : String.join(", ", course.getEnrolledStudents()))
                            .append("\n");
                    hasCourses = true;
                }
            }
            if (!hasCourses) {
                coursesText.append("No courses assigned.");
            }
            JTextArea coursesArea = new JTextArea(coursesText.toString());
            coursesArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(coursesArea), "My Courses", JOptionPane.PLAIN_MESSAGE);
        });

        JButton addGradeButton = new JButton("Add Grade");
        addGradeButton.addActionListener(e -> {
            String[] myCourses = courses.stream()
                .filter(c -> c.getInstructor().equals(currentUser.getUsername()))
                .map(Course::getName)
                .toArray(String[]::new);
            if (myCourses.length == 0) {
                JOptionPane.showMessageDialog(frame, "You are not assigned to any courses!");
                return;
            }
            String courseName = (String) JOptionPane.showInputDialog(frame, "Select Course:", "Add Grade", JOptionPane.PLAIN_MESSAGE, null, myCourses, myCourses[0]);
            if (courseName != null) {
                for (Course course : courses) {
                    if (course.getName().equals(courseName)) {
                        String[] enrolledStudents = course.getEnrolledStudents().toArray(new String[0]);
                        if (enrolledStudents.length == 0) {
                            JOptionPane.showMessageDialog(frame, "No students enrolled in this course!");
                            return;
                        }
                        String studentName = (String) JOptionPane.showInputDialog(frame, "Select Student:", "Add Grade", JOptionPane.PLAIN_MESSAGE, null, enrolledStudents, enrolledStudents[0]);
                        if (studentName != null) {
                            String gradeStr = JOptionPane.showInputDialog(frame, "Enter Grade (0-100):");
                            try {
                                double grade = Double.parseDouble(gradeStr);
                                if (grade >= 0 && grade <= 100) {
                                    course.addGrade(studentName, grade); 
                                    CoursesManagementSystem.refreshData();
                                    JOptionPane.showMessageDialog(frame, "Grade " + grade + " added for " + studentName + " in " + courseName + "!");
                                } else {
                                    JOptionPane.showMessageDialog(frame, "Grade must be between 0 and 100!");
                                }
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(frame, "Invalid grade format!");
                            }
                        }
                        break;
                    }
                }
            }
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(150, 50, 50));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> {
            logoutCallback.run();
        });

        panel.add(viewCoursesButton);
        panel.add(addGradeButton);
        panel.add(logoutButton);

        frame.getContentPane().removeAll();
        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }
}