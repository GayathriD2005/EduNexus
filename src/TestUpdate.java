import dao.StudentDAO;
import model.Student;

public class TestUpdate {

    public static void main(String[] args) {

        Student student = new Student(
                2,
                "Arun Kumar",
                22,"Male",
                "Java Development",
                "arunkumar@gmail.com",
                "9876543210",
                "Chennai"
        );

        StudentDAO dao = new StudentDAO();

        boolean result = dao.updateStudent(student);

        if (result) {
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }
}