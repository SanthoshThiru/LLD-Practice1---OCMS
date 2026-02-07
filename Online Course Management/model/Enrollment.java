public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private String status;

    public Enrollment(int enrollmentId, int studentId, int courseId) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = "ENROLLED";
    }

    public int getEnrollmentId() { return enrollmentId; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
