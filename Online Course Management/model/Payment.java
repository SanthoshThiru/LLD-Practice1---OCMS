public class Payment {
    private int paymentId;
    private int enrollmentId;
    private int amount;
    private String status;

    public Payment(int paymentId, int enrollmentId, int amount) {
        this.paymentId = paymentId;
        this.enrollmentId = enrollmentId;
        this.amount = amount;
        this.status = "PENDING";
    }

    public int getPaymentId() { return paymentId; }
    public int getEnrollmentId() { return enrollmentId; }
    public int getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
