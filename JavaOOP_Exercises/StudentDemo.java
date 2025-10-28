import java.util.ArrayList;

class Student {
    private String name;
    private String grade;
    private ArrayList<String> courses;

    // Constructor
    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
        this.courses = new ArrayList<>();
    }

    // Method to add a course
    public void addCourse(String course) {
        if (!courses.contains(course)) {
            courses.add(course);
            System.out.println("Added course: " + course);
        } else {
            System.out.println("Course already exists: " + course);
        }
    }

    // Method to remove a course
    public void removeCourse(String course) {
        if (courses.remove(course)) {
            System.out.println("Removed course: " + course);
        } else {
            System.out.println("Course not found: " + course);
        }
    }

    // Method to print student details
    public void printStudent() {
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
        System.out.println("Courses: " + courses);
    }

    public static void main(String[] args) {
        Student student = new Student("John Doe", "10th");
        student.addCourse("Mathematics");
        student.addCourse("Science");
        student.addCourse("English");
        student.printStudent();

        student.removeCourse("Science");
        student.printStudent();
    }
}