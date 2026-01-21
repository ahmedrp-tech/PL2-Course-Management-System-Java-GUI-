public class User extends Person {
    private String password;
    private String email;
    private String role;
    private String branch;

    public User(String username, String password, String email, String role, String branch) {
        super(username);
        this.password = password;
        this.email = email;
        this.role = role;
        this.branch = branch;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Username: " + getUsername() + ", Role: " + role + ", Branch: " + branch;
    }
}