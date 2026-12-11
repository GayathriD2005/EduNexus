
import dao.StudentDAO;
import model.Student;

public class TestStudent {

    public static void main(String[] args) {

        Student student = new Student(
                0,
                "Kamali",
                21,
                "Male",
                "Artificial Intelligence",
                "kamali@gmail.com",
                "9159313186",
                "Chennai"
        );

        StudentDAO dao = new StudentDAO();

        boolean result = dao.addStudent(student);

        if (result) {
            System.out.println("Student Added Successfully!");
        } else {
            System.out.println("Student Addition Failed!");
        }
    }
}