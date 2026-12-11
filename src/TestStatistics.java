import java.util.Scanner;
import dao.StudentDAO;

public class TestStatistics {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        System.out.println("1. Sort by Name");
        System.out.println("2. Sort by Age");
        System.out.println("3. Total Student Count");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

        case 1:
            dao.sortByName();
            break;

        case 2:
            dao.sortByAge();
            break;

        case 3:
            System.out.println("Total Students: " + dao.getStudentCount());
            break;

        default:
            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
