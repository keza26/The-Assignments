import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Collections {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Set<Enrollment> enrollments = new HashSet<>();

    public void addStudent(Student student) {
        if (students.contains(student)) {
            throw new IllegalArgumentException("Student already exists");
        } else {
            students.add(student);
        }
    }

    public void enrollStudent(Student student, Course course, double grade) {
        for (Enrollment e : enrollments) {
            if (e.getStudent().equals(student) &&
                    e.getCourse().equals(course)) {
                throw new IllegalArgumentException("Student already enrolled");
            }
        }
        Enrollment enrollment = new Enrollment(student, course, grade);
        enrollments.add(enrollment);
    }
}