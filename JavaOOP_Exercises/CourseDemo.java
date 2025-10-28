class Course {
    protected String courseName;
    protected String instructor;
    protected int credits;

    // Constructor
    public Course(String courseName, String instructor, int credits) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
    }

    // Display course details
    public void displayDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Instructor: " + instructor);
        System.out.println("Credits: " + credits);
    }
}

class OnlineCourse extends Course {
    private String platform;
    private int duration; // in hours

    // Constructor
    public OnlineCourse(String courseName, String instructor, int credits, String platform, int duration) {
        super(courseName, instructor, credits);
        this.platform = platform;
        this.duration = duration;
    }

    // Display details, including online-specific attributes
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Platform: " + platform);
        System.out.println("Duration: " + duration + " hours");
    }

    // Check if eligible for certificate (e.g., if duration >= 20 hours)
    public boolean isEligibleForCertificate() {
        return duration >= 20;
    }
}

public class CourseDemo {
    public static void main(String[] args) {
        Course c = new Course("Calculus I", "Dr. Smith", 4);
        System.out.println("On-campus Course:");
        c.displayDetails();

        System.out.println("\nOnline Course:");
        OnlineCourse oc = new OnlineCourse("Java Programming", "Ms. Lee", 3, "Udemy", 25);
        oc.displayDetails();
        System.out.println("Eligible for certificate? " + (oc.isEligibleForCertificate() ? "Yes" : "No"));

        OnlineCourse oc2 = new OnlineCourse("Intro to HTML", "Mr. Adams", 2, "Coursera", 10);
        oc2.displayDetails();
        System.out.println("Eligible for certificate? " + (oc2.isEligibleForCertificate() ? "Yes" : "No"));
    }
}