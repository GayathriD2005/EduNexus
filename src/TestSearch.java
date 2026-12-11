import dao.StudentDAO;
import model.Student;

public class TestSearch {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student student = dao.searchStudent(2);

        if (student != null) {

            System.out.println("Student Found!");
            System.out.println("ID: " + student.getStudentId());
            System.out.println("Name: " + student.getStudentName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Course: " + student.getCourse());
            System.out.println("Email: " + student.getEmail());

        } else {
            System.out.println("Student Not Found!");
        }
    }
}