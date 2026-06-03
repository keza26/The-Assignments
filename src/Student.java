public class Student {
    private int studentId;
    private String studentname;
    private String gender;


    public Student(int studentId, String studentname, String gender) {
        this.studentId = studentId;
        this.studentname = studentname;
        this.gender = gender;

    }

    public int getId() {
        return studentId;
    }

    public void setId(int Id) {
        this.studentId = Id;
    }

    public String getName() {
        return studentname;
    }

    public void setName(String name) {
        this.studentname = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public void displayInfo() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + studentname);
        System.out.println("Gender: " + gender);
    }
}
