import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import javax.swing.*;

public class CoursesManagementSystem {
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Survey> surveys = new ArrayList<>();
    static User currentUser;
    static JFrame frame;

    public static void main(String[] args) {
        loadDataFromFiles();
        initializeDefaultData();
        showLoginScreen();
    }

    public static void loadDataFromFiles() {
        
        HashSet<String> usernames = new HashSet<>();
        File userFile = new File("users.txt");
        if (userFile.exists() && userFile.length() > 0) {
            try (BufferedReader br = new BufferedReader(new FileReader(userFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length == 5) {
                        String username = parts[0].trim();
                        if (!usernames.contains(username)) {
                            users.add(new User(username, parts[1].trim(), parts[2].trim(), parts[3].trim(), parts[4].trim()));
                            usernames.add(username);
                        }
                    } else {
                        System.out.println(line);
                    }
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }

        
        HashSet<String> courseNames = new HashSet<>();
        File courseFile = new File("courses.txt");
        if (courseFile.exists() && courseFile.length() > 0) {
            try (BufferedReader br = new BufferedReader(new FileReader(courseFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        String courseName = parts[0].trim();
                        if (!courseNames.contains(courseName)) {
                            Course course = new Course(courseName, parts[1].trim(), parts[2].trim());
                            if (parts.length > 3) {
                                for (int i = 3; i < parts.length; i += 2) {
                                    if (i + 1 < parts.length) {
                                        course.addEnrolledStudent(parts[i].trim());
                                        try {
                                            double grade = Double.parseDouble(parts[i + 1].trim());
                                            course.addGrade(parts[i].trim(), grade);
                                        } catch (NumberFormatException ex) {
                                            System.out.println("خطأ في تحميل الدرجة لـ " + parts[i] + ": " + parts[i + 1]);
                                        }
                                    } else {
                                        course.addEnrolledStudent(parts[i].trim());
                                    }
                                }
                            }
                            courses.add(course);
                            courseNames.add(courseName);
                            System.out.println("Loaded course: " + course.getName() + ", Branch: " + course.getBranch());
                        }
                    } else {
                        System.out.println( line);
                    }
                }
            } catch (IOException ex) {
                System.out.println(  ex.getMessage());
            }
        }

        File surveyFile = new File("surveys.txt");
        if (surveyFile.exists() && surveyFile.length() > 0) {
            try (BufferedReader br = new BufferedReader(new FileReader(surveyFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    try {
                        surveys.add(Survey.fromFileString(line));
                    } catch (IllegalArgumentException ex) {
                        System.out.println(line);
                    }
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public static void saveDataToFiles() {
        try (FileWriter fw = new FileWriter("users.txt")) {
            for (User user : users) {
                fw.write(user.getUsername() + "," + user.getPassword() + "," + user.getEmail() + "," + user.getRole() + "," + user.getBranch() + "\n");
            }
        } catch (IOException ex) {
            System.err.println( ex.getMessage());
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }

        try (FileWriter fw = new FileWriter("courses.txt")) {
            for (Course course : courses) {
                StringBuilder line = new StringBuilder(course.getName() + "," + course.getInstructor() + "," + course.getBranch());
                for (String student : course.getEnrolledStudents()) {
                    line.append(",").append(student);
                    Double grade = course.getStudentGrades().get(student);
                    if (grade != null) {
                        line.append(",").append(grade);
                    }
                }
                fw.write(line + "\n");
            }
        } catch (IOException ex) {
            System.err.println( ex.getMessage());
            JOptionPane.showMessageDialog(frame,  ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }

        try (FileWriter fw = new FileWriter("surveys.txt")) {
            for (Survey survey : surveys) {
                fw.write(survey.toFileString() + "\n");
            }
        } catch (IOException ex) {
            System.err.println( ex.getMessage());
            JOptionPane.showMessageDialog(frame,  ex.getMessage(), "خطأ", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void refreshData() {
        saveDataToFiles();
        users.clear();
        courses.clear();
        surveys.clear();
        loadDataFromFiles();
    }

    public static void initializeDefaultData() {
        if (users.isEmpty()) {
            users.add(new User("admin", "admin123", "admin@x.com", "Admin", "None"));
            saveDataToFiles();
        }
    }

    public static void showLoginScreen() {
        frame = new JFrame("Courses Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBackground(new Color(180, 200, 230));

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();
        JButton loginButton = new JButton("Login");

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            for (User user : users) {
                if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                    currentUser = user;
                    if (user.getRole().equals("Admin")) {
                        new AdminPanel(frame, users, courses, surveys, CoursesManagementSystem::showLoginScreen);
                    } else if (user.getRole().equals("Instructor")) {
                        new InstructorPanel(frame, courses, currentUser, CoursesManagementSystem::showLoginScreen);
                    } else if (user.getRole().equals("Student")) {
                        new StudentPanel(frame, currentUser, courses, surveys, CoursesManagementSystem::showLoginScreen);
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Invalid username or password!");
        });

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel(""));
        panel.add(loginButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}