package dao;

import java.sql.*;

import database.dbConnection;
import model.Student;

public class StudentDAO {

	public boolean addStudent(Student student) {

	    String query = "INSERT INTO students(student_name, age, gender, course, email, phone, address) VALUES(?,?,?,?,?,?,?)";

	    try (Connection con = dbConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(query)) {

	        ps.setString(1, student.getStudentName());
	        ps.setInt(2, student.getAge());
	        ps.setString(3, student.getGender());
	        ps.setString(4, student.getCourse());
	        ps.setString(5, student.getEmail());
	        ps.setString(6, student.getPhone());
	        ps.setString(7, student.getAddress());

	        int result = ps.executeUpdate();

	        return result > 0;

	    } catch (SQLIntegrityConstraintViolationException e) {

	        System.out.println("Email already exists! Please use another email.");
	        return false;

	    } catch (SQLException e) {

	        System.out.println("Error adding student!");
	        e.printStackTrace();
	        return false;
	    }
	}
    public boolean removeStudent(int studentId) {

        String query = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Error removing student!");
            e.printStackTrace();
            return false;
        }
    }
    
    public Student searchStudent(int studentId) {

        String query = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("course"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address")
                );

                return student;
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
            e.printStackTrace();
        }

        return null;
    }
    
    public boolean updateStudent(Student student) {

        String query = "UPDATE students SET student_name = ?, age = ?, "
                + "gender = ?, course = ?, email = ?, phone = ?, "
                + "address = ? WHERE student_id = ?";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getStudentName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getGender());
            ps.setString(4, student.getCourse());
            ps.setString(5, student.getEmail());
            ps.setString(6, student.getPhone());
            ps.setString(7, student.getAddress());
            ps.setInt(8, student.getStudentId());

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("Error updating student!");
            e.printStackTrace();
            return false;
        }
    }
    
    public void displayAllStudents() {

        String query = "SELECT * FROM students";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------------");
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Address: " + rs.getString("address"));
            }

            if (!found) {
                System.out.println("No Student Records Found!");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying students!");
            e.printStackTrace();
        }
    }
    
    public void searchByName(String name) {

        String query = "SELECT * FROM students WHERE student_name LIKE ?";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
            }

            if (!found) {
                System.out.println("No matching student found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void searchByCourse(String course) {

        String query = "SELECT * FROM students WHERE course LIKE ?";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, "%" + course + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
            }

            if (!found) {
                System.out.println("No students found in this course!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void sortByName() {

        String query = "SELECT * FROM students ORDER BY student_name ASC";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Age: " + rs.getInt("age"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void sortByAge() {

        String query = "SELECT * FROM students ORDER BY age ASC";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public int getStudentCount() {

        String query = "SELECT COUNT(*) FROM students";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    
    public void courseStatistics() {

        String query = "SELECT course, COUNT(*) AS total "
                     + "FROM students GROUP BY course";

        try (Connection con = dbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("------ COURSE STATISTICS ------");

            while (rs.next()) {

                System.out.println(
                    rs.getString("course") + " : "
                    + rs.getInt("total") + " students"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}