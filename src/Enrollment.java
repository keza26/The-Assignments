public class Enrollment {
    private Student student;
    private Course course;
    private double grades;

    public Enrollment(Student student, Course course, double grades) {
        this.student = student;
        this.course = course;
        this.grades = grades;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getGrades() {
        return grades;
    }

    public void setGrades(double grades) {
        this.grades = grades;
    }
    public void displayInfo() {
        System.out.println("Student: " + student.getName());
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Grades: " + grades);
    }
}
