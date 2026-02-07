public class Course {
    private int courseId;
    private String title;
    private int price;
    private int instructorId;

    public Course(int courseId, String title, int price, int instructorId) {
        this.courseId = courseId;
        this.title = title;
        this.price = price;
        this.instructorId = instructorId;
    }

    public int getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public int getPrice() { return price; }
}
