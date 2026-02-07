import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        SubmissionService submissionService = new SubmissionService();
        PaymentService paymentService = new PaymentService();

        int studentId = 1;
        int courseId = 1;
        int enrollmentId = 1;
        int submissionId = 1;
        int paymentId = 1;

        while (true) {
            System.out.println("\n--- Online Course Management System ---");
            System.out.println("1. Register Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student to Course");
            System.out.println("4. Submit Assignment");
            System.out.println("5. Evaluate Submission");
            System.out.println("6. Make Payment");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student student = new Student(
                            studentId,
                            "Santhosh",
                            "santhosh@mail.com",
                            "9999999999"
                    );
                    studentService.registerStudent(student);
                    studentId++;
                    break;

                case 2:
                    Course course = new Course(
                            courseId,
                            "Java Programming",
                            1000,
                            1
                    );
                    courseService.addCourse(course);
                    courseId++;
                    break;

                case 3:
                    Enrollment enrollment = new Enrollment(
                            enrollmentId,
                            1,
                            1
                    );
                    enrollmentService.enrollStudent(enrollment);
                    enrollmentId++;
                    break;

                case 4:
                    Submission submission = new Submission(
                            submissionId,
                            1,
                            1
                    );
                    submissionService.submitAssignment(submission);
                    submissionId++;
                    break;

                case 5:
                    System.out.print("Enter submission ID: ");
                    int subId = sc.nextInt();
                    System.out.print("Enter marks: ");
                    int marks = sc.nextInt();

                    submissionService.evaluateSubmission(subId, marks);
                    break;

                case 6:
                    Payment payment = new Payment(
                            paymentId,
                            1,  
                            1000
                    );
                    paymentService.processPayment(payment);
                    paymentId++;
                    break;

                case 7:
                    System.out.println("Exiting system. Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
