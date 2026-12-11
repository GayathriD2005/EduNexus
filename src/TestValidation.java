import java.util.Scanner;

import model.Student;
import service.StudentService;

public class TestValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter course: ");
        String course = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        Student student = new Student(
            0, name, age, gender, course, email, phone, address
        );

        StudentService service = new StudentService();

        boolean result = service.registerStudent(student);

        if (result) {
            System.out.println("Student Registered Successfully!");
        } else {
            System.out.println("Student Registration Failed!");
        }

        sc.close();
    }
}