import java.util.Scanner;
import dao.StudentDAO;

public class TestAdvancedSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        System.out.println("1. Search by Name");
        System.out.println("2. Search by Course");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        sc.nextLine();

        switch (choice) {

        case 1:
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            dao.searchByName(name);
            break;

        case 2:
            System.out.print("Enter course: ");
            String course = sc.nextLine();

            dao.searchByCourse(course);
            break;

        default:
            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}