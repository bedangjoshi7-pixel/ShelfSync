package view;

public class Member {

    private String studentId;
    private String fullName;
    private String username;
    private String email;
    private String status;

    // Constructor
    public Member(String studentId, String fullName, String username,
                  String email, String status) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.username = username;
        this.email = email;
        this.status = status;
    }

    // Get member details
    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    // Update member details
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}