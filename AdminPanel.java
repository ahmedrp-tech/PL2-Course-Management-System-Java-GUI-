import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class AdminPanel {
    public AdminPanel(JFrame frame, ArrayList<User> users, ArrayList<Course> courses, ArrayList<Survey> surveys, Runnable logoutCallback) {
        JPanel panel = new JPanel(new GridLayout(12, 2, 10, 10));
        panel.setBackground(new Color(180, 200, 230));

        JButton addUserButton = new JButton("Add User");
        addUserButton.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(frame, "Enter Username:");
            String password = JOptionPane.showInputDialog(frame, "Enter Password:");
            String email = JOptionPane.showInputDialog(frame, "Enter Email:");
            String role = (String) JOptionPane.showInputDialog(frame, "Select Role:", "Add User", JOptionPane.PLAIN_MESSAGE, null, new String[]{"Admin", "Instructor", "Student"}, "Admin");
            String branch = role.equals("Student") ? (String) JOptionPane.showInputDialog(frame, "Select Branch:", "Add User", JOptionPane.PLAIN_MESSAGE, null, new String[]{"CS", "IT", "IS", "AI"}, "CS") : "None";

            if (username != null && password != null && email != null && role != null && !username.isEmpty() && !password.isEmpty() && !email.isEmpty()) {
                boolean userExists = users.stream().anyMatch(u -> u.getUsername().equals(username));
                if (userExists) {
                    JOptionPane.showMessageDialog(frame, "Username already exists!");
                } else {
                    users.add(new User(username, password, email, role, branch));
                    CoursesManagementSystem.refreshData();
                    
                    boolean userAdded = users.stream().anyMatch(u -> u.getUsername().equals(username));
                    if (userAdded) {
                        JOptionPane.showMessageDialog(frame, "User " + username + " added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add user. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        JButton editUserButton = new JButton("Edit User");
        editUserButton.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(frame, "Enter Username to Edit:");
            if (username != null && !username.isEmpty()) {
                User userToEdit = null;
                for (User user : users) {
                    if (user.getUsername().equals(username)) {
                        userToEdit = user;
                        break;
                    }
                }
                if (userToEdit == null) {
                    JOptionPane.showMessageDialog(frame, "User not found!");
                    return;
                }

                String newPassword = JOptionPane.showInputDialog(frame, "Enter New Password (leave blank to keep current):", userToEdit.getPassword());
                String newEmail = JOptionPane.showInputDialog(frame, "Enter New Email (leave blank to keep current):", userToEdit.getEmail());
                String newRole = (String) JOptionPane.showInputDialog(frame, "Select New Role (leave as is to keep current):", "Edit User", JOptionPane.PLAIN_MESSAGE, null, new String[]{"Admin", "Instructor", "Student"}, userToEdit.getRole());
                String newBranch = newRole.equals("Student") ? (String) JOptionPane.showInputDialog(frame, "Select New Branch:", "Edit User", JOptionPane.PLAIN_MESSAGE, null, new String[]{"CS", "IT", "IS", "AI"}, userToEdit.getBranch()) : "None";

                if (newPassword != null && !newPassword.isEmpty()) userToEdit.setPassword(newPassword);
                if (newEmail != null && !newEmail.isEmpty()) userToEdit.setEmail(newEmail);
                if (newRole != null) userToEdit.setRole(newRole);
                if (newBranch != null && newRole.equals("Student")) userToEdit.setBranch(newBranch);

                CoursesManagementSystem.refreshData();
                JOptionPane.showMessageDialog(frame, "User " + username + " updated successfully!");
            }
        });

        JButton deleteUserButton = new JButton("Delete User");
        deleteUserButton.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(frame, "Enter Username to Delete:");
            if (username != null && !username.isEmpty()) {
                boolean removed = users.removeIf(u -> u.getUsername().equals(username));
                if (removed) {
                    CoursesManagementSystem.refreshData();
                    JOptionPane.showMessageDialog(frame, "User " + username + " deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "User not found!");
                }
            }
        });

        JButton addCourseButton = new JButton("Add Course");
        addCourseButton.addActionListener(e -> {
            String courseName = JOptionPane.showInputDialog(frame, "Enter Course Name:");
            String[] instructors = users.stream().filter(u -> u.getRole().equals("Instructor")).map(User::getUsername).toArray(String[]::new);
            if (instructors.length == 0) {
                JOptionPane.showMessageDialog(frame, "No instructors available. Please add an instructor first.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String instructor = (String) JOptionPane.showInputDialog(frame, "Select Instructor:", "Add Course", JOptionPane.PLAIN_MESSAGE, null, instructors, instructors[0]);
            String branch = (String) JOptionPane.showInputDialog(frame, "Select Branch:", "Add Course", JOptionPane.PLAIN_MESSAGE, null, new String[]{"CS", "IT", "IS", "AI"}, "CS");

            if (courseName != null && instructor != null && branch != null && !courseName.isEmpty()) {
                boolean courseExists = courses.stream().anyMatch(c -> c.getName().equals(courseName));
                if (courseExists) {
                    JOptionPane.showMessageDialog(frame, "Course already exists!");
                } else {
                    courses.add(new Course(courseName, instructor, branch));
                    CoursesManagementSystem.refreshData();
                    // نتأكد إن الكورس اتضاف فعلاً
                    boolean courseAdded = courses.stream().anyMatch(c -> c.getName().equals(courseName));
                    if (courseAdded) {
                        JOptionPane.showMessageDialog(frame, "Course " + courseName + " added successfully!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add course. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        JButton deleteCourseButton = new JButton("Delete Course");
        deleteCourseButton.addActionListener(e -> {
            String courseName = JOptionPane.showInputDialog(frame, "Enter Course Name to Delete:");
            if (courseName != null && !courseName.isEmpty()) {
                boolean removed = courses.removeIf(c -> c.getName().equals(courseName));
                if (removed) {
                    CoursesManagementSystem.refreshData();
                    JOptionPane.showMessageDialog(frame, "Course " + courseName + " deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Course not found!");
                }
            }
        });

        JButton viewUsersButton = new JButton("View All Users");
        viewUsersButton.addActionListener(e -> {
            StringBuilder usersText = new StringBuilder();
            usersText.append("=== All Users ===\n");
            for (User user : users) {
                usersText.append("Username: ").append(user.getUsername())
                        .append(", Role: ").append(user.getRole())
                        .append(", Email: ").append(user.getEmail())
                        .append(", Branch: ").append(user.getBranch())
                        .append("\n");
            }
            JTextArea usersArea = new JTextArea(usersText.toString());
            usersArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(usersArea), "All Users", JOptionPane.PLAIN_MESSAGE);
        });

        JButton viewCoursesButton = new JButton("View All Courses");
        viewCoursesButton.addActionListener(e -> {
            StringBuilder coursesText = new StringBuilder();
            coursesText.append("=== All Courses ===\n");
            for (Course course : courses) {
                coursesText.append("Course: ").append(course.getName())
                        .append(", Instructor: ").append(course.getInstructor())
                        .append(", Branch: ").append(course.getBranch())
                        .append("\n");
            }
            if (coursesText.length() == 0) {
                coursesText.append("No courses available.");
            }
            JTextArea coursesArea = new JTextArea(coursesText.toString());
            coursesArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(coursesArea), "All Courses", JOptionPane.PLAIN_MESSAGE);
        });

        JButton viewSurveysButton = new JButton("View All Surveys");
        viewSurveysButton.addActionListener(e -> {
            StringBuilder surveysText = new StringBuilder();
            surveysText.append("=== All Surveys ===\n");
            for (Survey survey : surveys) {
                surveysText.append("Course: ").append(survey.getCourseName())
                        .append(", Feedback: ").append(survey.getFeedback())
                        .append(", Student: ").append(survey.getStudentName())
                        .append("\n");
            }
            if (surveysText.length() == 0) {
                surveysText.append("No surveys available.");
            }
            JTextArea surveysArea = new JTextArea(surveysText.toString());
            surveysArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(surveysArea), "All Surveys", JOptionPane.PLAIN_MESSAGE);
        });

        JButton generateReportButton = new JButton("Generate Full Report");
        generateReportButton.addActionListener(e -> {
            StringBuilder reportText = new StringBuilder();
            reportText.append("=== Full System Report ===\n\n");
            reportText.append("Total Users: ").append(users.size()).append("\n");
            reportText.append("Total Courses: ").append(courses.size()).append("\n");
            reportText.append("Total Surveys: ").append(surveys.size()).append("\n\n");

            reportText.append("=== Courses and Students ===\n");
            for (Course course : courses) {
                reportText.append("Course: ").append(course.getName())
                        .append(", Instructor: ").append(course.getInstructor())
                        .append(", Branch: ").append(course.getBranch())
                        .append("\n");
                reportText.append("Enrolled Students:\n");
                if (course.getEnrolledStudents().isEmpty()) {
                    reportText.append("  No students enrolled.\n");
                } else {
                    for (String student : course.getEnrolledStudents()) {
                        double grade = course.getStudentGrades().getOrDefault(student, 0.0);
                        reportText.append("  - ").append(student)
                                .append(": Grade = ").append(grade)
                                .append("\n");
                    }
                }
                reportText.append("\n");
            }

            JTextArea reportArea = new JTextArea(reportText.toString());
            reportArea.setEditable(false);
            JOptionPane.showMessageDialog(frame, new JScrollPane(reportArea), "Full System Report", JOptionPane.PLAIN_MESSAGE);
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(150, 50, 50));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> {
            logoutCallback.run();
        });

        panel.add(addUserButton);
        panel.add(editUserButton);
        panel.add(deleteUserButton);
        panel.add(addCourseButton);
        panel.add(deleteCourseButton);
        panel.add(viewUsersButton);
        panel.add(viewCoursesButton);
        panel.add(viewSurveysButton);
        panel.add(generateReportButton);
        panel.add(logoutButton);

        frame.getContentPane().removeAll();
        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }
}