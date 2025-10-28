import java.util.ArrayList;
import java.util.List;

// Student class
class Student {
    private String name;
    public Student(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }
}

// Teacher class
class Teacher {
    private String name;
    public Teacher(String name) {
        this.name = name;
    }
    public String toString() {
        return name;
    }
}

// SchoolClass class (to avoid conflict with Java's Class)
class SchoolClass {
    private String className;
    private Teacher teacher;
    private List<Student> students;

    public SchoolClass(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public String toString() {
        return "Class: " + className + ", Teacher: " + teacher + ", Students: " + students;
    }
}

// School class
class School {
    private List<Student> students;
    private List<Teacher> teachers;
    private List<SchoolClass> classes;

    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        classes = new ArrayList<>();
    }

    // Add/remove student
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("Added student: " + s);
    }
    public void removeStudent(Student s) {
        if (students.remove(s)) {
            System.out.println("Removed student: " + s);
        } else {
            System.out.println("Student not found: " + s);
        }
    }

    // Add/remove teacher
    public void addTeacher(Teacher t) {
        teachers.add(t);
        System.out.println("Added teacher: " + t);
    }
    public void removeTeacher(Teacher t) {
        if (teachers.remove(t)) {
            System.out.println("Removed teacher: " + t);
        } else {
            System.out.println("Teacher not found: " + t);
        }
    }

    // Create class
    public void createClass(String className, Teacher t) {
        if (!teachers.contains(t)) {
            System.out.println("Teacher not found: " + t);
            return;
        }
        SchoolClass sc = new SchoolClass(className, t);
        classes.add(sc);
        System.out.println("Created class: " + className + " with teacher " + t);
    }

    // Add student to class
    public void addStudentToClass(String className, Student s) {
        for (SchoolClass sc : classes) {
            if (sc.toString().contains(className)) {
                sc.addStudent(s);
                System.out.println("Added student " + s + " to class " + className);
                return;
            }
        }
        System.out.println("Class not found: " + className);
    }

    // Print all info
    public void printInfo() {
        System.out.println("Students: " + students);
        System.out.println("Teachers: " + teachers);
        System.out.println("Classes:");
        for (SchoolClass sc : classes) {
            System.out.println("  " + sc);
        }
    }

    public static void main(String[] args) {
        School school = new School();

        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");
        Teacher t1 = new Teacher("Ms. Smith");
        Teacher t2 = new Teacher("Mr. Brown");

        school.addStudent(s1);
        school.addStudent(s2);
        school.addTeacher(t1);
        school.addTeacher(t2);

        school.createClass("Math101", t1);
        school.createClass("History201", t2);

        school.addStudentToClass("Math101", s1);
        school.addStudentToClass("Math101", s2);
        school.addStudentToClass("History201", s2);

        school.printInfo();

        school.removeStudent(s1);
        school.removeTeacher(t2);
        school.printInfo();
    }
}