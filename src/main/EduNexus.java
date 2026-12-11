package main;

import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

public class EduNexus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("WELCOME TO EDUNEXUS");

        if (!AdminLogin.login()) {
            System.out.println("Application Terminated!");
            return;
        }

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n========== EDUNEXUS ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Search Student by Name");
            System.out.println("7. Search Student by Course");
            System.out.println("8. Sort Students by Name");
            System.out.println("9. Sort Students by Age");
            System.out.println("10. Total Student Count");
            System.out.println("11. Course Statistics");
            System.out.println("12. Dashboard");
            System.out.println("13. Logout");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            case 1:
                addStudent(sc, dao);
                break;

            case 2:
                System.out.print("Enter Student ID: ");
                int removeId = sc.nextInt();
                sc.nextLine();

                System.out.println(
                    dao.removeStudent(removeId)
                    ? "Student Removed Successfully!"
                    : "Student Not Found!"
                );
                break;

            case 3:
                System.out.print("Enter Student ID: ");
                int searchId = sc.nextInt();
                sc.nextLine();

                Student student = dao.searchStudent(searchId);

                if (student != null) {
                    displayStudent(student);
                } else {
                    System.out.println("Student Not Found!");
                }
                break;

            case 4:
                updateStudent(sc, dao);
                break;

            case 5:
                dao.displayAllStudents();
                break;

            case 6:
                System.out.print("Enter Student Name: ");
                dao.searchByName(sc.nextLine());
                break;

            case 7:
                System.out.print("Enter Course: ");
                dao.searchByCourse(sc.nextLine());
                break;

            case 8:
                dao.sortByName();
                break;

            case 9:
                dao.sortByAge();
                break;

            case 10:
                System.out.println(
                    "Total Students: " + dao.getStudentCount()
                );
                break;

            case 11:
                dao.courseStatistics();
                break;

            case 12:
                dashboard Dashboard = new dashboard();
                Dashboard.displayDashboard();
                break;

            case 13:
                System.out.println("Logging out...");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 13);

        sc.close();
    }
    
    public static void addStudent(Scanner sc, StudentDAO dao) {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        Student student = new Student(
            0, name, age, gender, course, email, phone, address
        );

        service.StudentService studentService =
                new service.StudentService();

        if (studentService.registerStudent(student)) {
            System.out.println("Student Added Successfully!");
        } else {
            System.out.println("Student Registration Failed!");
        }
    }
    
    public static void updateStudent(Scanner sc, StudentDAO dao) {

        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student existing = dao.searchStudent(id);

        if (existing == null) {
            System.out.println("Student Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter New Course: ");
        String course = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();

        Student student = new Student(
            id, name, age, gender, course, email, phone, address
        );

        if (dao.updateStudent(student)) {
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Update Failed!");
        }
    }
    
    public static void displayStudent(Student student) {

        System.out.println("\n------ STUDENT DETAILS ------");

        System.out.println("ID: " + student.getStudentId());
        System.out.println("Name: " + student.getStudentName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Gender: " + student.getGender());
        System.out.println("Course: " + student.getCourse());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Phone: " + student.getPhone());
        System.out.println("Address: " + student.getAddress());
    }
    
    
}