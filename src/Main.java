public class Main {
    public static void main(String[] args) {

        // Question 1: Container

        System.out.println("===== Question 1: Container =====");


        Container<String> studentname = new Container<>();
        studentname.save("Gloria");
        System.out.println("Student Name: " + studentname.retrieve());


        Container<Integer> studentAge = new Container<>();
        studentAge.save(18);
        System.out.println("Student Age: " + studentAge.retrieve());


        Container<Double> studentGpa = new Container<>();
        studentGpa.save(4.74);
        System.out.println("Student GPA: " + studentGpa.retrieve());


        // Question 2: Notification Service

        System.out.println("\n===== Question 2: Notification Service =====");

        Notification service = new Notification();


        service.sendNotification("Your order has been placed!");


        service.sendNotification(404);


        service.sendNotification(250.45);



    }
}