import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class StudentPanel {
    public StudentPanel(JFrame frame, User currentUser, ArrayList<Course> courses, ArrayList<Survey> surveys, Runnable logoutCallback) {
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBackground(new Color(200, 220, 230));

        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getUsername() + "!");
        panel.add(welcomeLabel);
        panel.add(new JLabel(""));

        JButton viewCoursesButton = new JButton("View My Courses");
        viewCoursesButton.addActionListener(e -> {
            StringBuilder coursesText = new StringBuilder();
            coursesText.append("=== My Courses ===\n");
            boolean hasCourses = false;
            for (Course course : courses) {
                if (course.getEnrolledStudents().contains(currentUser.getUsername())) {
                    coursesText.append("Course: ").append(course.getName())
                            .append(", Instructor: ").append(course.getInstructor())
                            .append(", Grade: ").append(course.getStudentGrades().getOrDefault(currentUser.getUsername(), 0.0))
                            .append("\n");
                    hasCourses = true;
                }
            }
            if (!hasCourses) {
                coursesText.append("No courses enrolled.");
            }
            JTextArea coursesArea = new JTextArea(coursesText.toString());
            coursesArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(coursesArea), "My Courses", JOptionPane.PLAIN_MESSAGE);
        });

        JButton enrollButton = new JButton("Enroll in Course");
        enrollButton.addActionListener(e -> {
            if (courses.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No courses available in the system!");
                return;
            }

            String[] availableCourses = courses.stream()
                .filter(c -> c.getBranch().equals(currentUser.getBranch()) && !c.getEnrolledStudents().contains(currentUser.getUsername()))
                .map(Course::getName)
                .toArray(String[]::new);

            if (availableCourses.length == 0) {
                StringBuilder debugInfo = new StringBuilder();
                debugInfo.append("No available courses for your branch (").append(currentUser.getBranch()).append(").\n");
                debugInfo.append("Available branches in system: ");
                courses.stream().map(Course::getBranch).distinct().forEach(b -> debugInfo.append(b).append(", "));
                JOptionPane.showMessageDialog(frame, debugInfo.toString(), "No Courses Available", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String courseName = (String) JOptionPane.showInputDialog(frame, "Select Course to Enroll:", "Enroll", JOptionPane.PLAIN_MESSAGE, null, availableCourses, availableCourses[0]);
            if (courseName != null) {
                for (Course course : courses) {
                    if (course.getName().equals(courseName)) {
                        course.addEnrolledStudent(currentUser.getUsername());
                        CoursesManagementSystem.refreshData();
                        JOptionPane.showMessageDialog(frame, "Successfully enrolled in " + courseName + "!");
                        break;
                    }
                }
            }
        });

        JButton submitSurveyButton = new JButton("Submit Survey");
        submitSurveyButton.addActionListener(e -> {
            if (courses.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No courses available to submit a survey for!");
                return;
            }
            String[] enrolledCourses = courses.stream()
                .filter(c -> c.getEnrolledStudents().contains(currentUser.getUsername()))
                .map(Course::getName)
                .toArray(String[]::new);
            if (enrolledCourses.length == 0) {
                JOptionPane.showMessageDialog(frame, "You are not enrolled in any courses!");
                return;
            }
            String courseName = (String) JOptionPane.showInputDialog(frame, "Select Course:", "Submit Survey", JOptionPane.PLAIN_MESSAGE, null, enrolledCourses, enrolledCourses[0]);
            if (courseName != null) {
                String feedback = JOptionPane.showInputDialog(frame, "Enter Feedback:");
                try {
                    if (feedback != null && !feedback.isEmpty()) {
                        surveys.add(new Survey(courseName, feedback, currentUser.getUsername()));
                        CoursesManagementSystem.refreshData();
                        JOptionPane.showMessageDialog(frame, "Survey submitted for " + courseName + "!");
                    }
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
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
        panel.add(enrollButton);
        panel.add(submitSurveyButton);
        panel.add(logoutButton);

        frame.getContentPane().removeAll();
        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }
}