import dao.StudentDAO;

public class TestDisplay {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        dao.displayAllStudents();
    }
}