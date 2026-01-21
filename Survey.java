public class Survey {
    private String courseName;
    private String feedback;
    private String studentName;

    public Survey(String courseName, String feedback, String studentName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (feedback == null || feedback.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }

        this.courseName = courseName;
        this.feedback = feedback;
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getFeedback() {
        return feedback;
    }

    public String getStudentName() {
        return studentName;
    }

    public String toFileString() {
        String safeCourseName = courseName.replace("|", "_");
        String safeFeedback = feedback.replace("|", "_");
        String safeStudentName = studentName.replace("|", "_");
        return safeCourseName + "|" + safeFeedback + "|" + safeStudentName;
    }

    public static Survey fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length != 3) {
            throw new IllegalArgumentException( line);
        }
        return new Survey(parts[0], parts[1], parts[2]);
    }

    @Override
    public String toString() {
        return "Course: " + courseName + ", Feedback: " + feedback + ", Student: " + studentName;
    }
}