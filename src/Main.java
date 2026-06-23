import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Collections collections = new Collections();
        Student student = null;
        Course course = null;
        Enrollment enrollment = null;
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student");
            System.out.println("4. Display Student");
            System.out.println("5. Display Course");
            System.out.println("6. Display Enrollment");
            System.out.println("7. Exit");
            System.out.println("Enter your choice:");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter Student ID:");
                    int studentId = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter Student Name:");
                    String studentName = input.nextLine();
                    System.out.println("Enter Gender:");
                    String gender = input.nextLine();
                    student = new Student(studentId, studentName, gender);
                    collections.addStudent(student);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("Enter Course ID:");
                    String courseId = input.nextLine();
                    System.out.println("Enter Course Name:");
                    String courseName = input.nextLine();
                    course = new Course(courseId, courseName);
                    System.out.println("Course added successfully!");
                    break;

                case 3:
                    if (student == null || course == null) {
                        System.out.println("Please add student and course first.");
                    } else {
                        System.out.println("Enter Grade:");
                        double grade = input.nextDouble();
                        enrollment = new Enrollment(student, course, grade);
                        collections.enrollStudent(student, course, grade);
                        System.out.println("Student enrolled successfully!");
                    }
                    break;

                case 4:
                    if (student != null) {
                        student.displayInfo();
                    } else {
                        System.out.println("No student available.");
                    }
                    break;

                case 5:
                    if (course != null) {
                        course.displayInfo();
                    } else {
                        System.out.println("No course available.");
                    }
                    break;

                case 6:
                    if (enrollment != null) {
                        enrollment.displayInfo();
                        if (enrollment.getGrades() >= 80) {
                            System.out.println("A");
                            System.out.println("PASS");
                        } else if (enrollment.getGrades() >= 70) {
                            System.out.println("B");
                            System.out.println("PASS");
                        } else if (enrollment.getGrades() >= 60) {
                            System.out.println("C");
                            System.out.println("PASS");
                        } else if (enrollment.getGrades() >= 50) {
                            System.out.println("D");
                            System.out.println("PASS");
                        } else {
                            System.out.println("F");
                            System.out.println("FAIL");
                        }
                    } else {
                        System.out.println("No enrollment available.");
                    }
                    break;

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 7);
        input.close();
    }
}