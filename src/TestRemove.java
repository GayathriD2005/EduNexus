import dao.StudentDAO;

public class TestRemove {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        boolean result = dao.removeStudent(1);

        if (result) {
            System.out.println("Student Removed Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }
}