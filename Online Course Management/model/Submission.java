public class Submission {
    private int submissionId;
    private int studentId;
    private int assignmentId;
    private int marks;
    private String status;

    public Submission(int submissionId, int studentId, int assignmentId) {
        this.submissionId = submissionId;
        this.studentId = studentId;
        this.assignmentId = assignmentId;
        this.status = "SUBMITTED";
    }

    public int getSubmissionId() { return submissionId; }
    public int getStudentId() { return studentId; }
    public int getAssignmentId() { return assignmentId; }
    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
