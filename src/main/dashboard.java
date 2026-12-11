package main;

import dao.StudentDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import database.dbConnection;

public class dashboard {

    public void displayDashboard() {

        StudentDAO dao = new StudentDAO();

        System.out.println("\n================================");
        System.out.println("          EDUNEXUS");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.println("\nWelcome, Admin!");

        System.out.println("\nTotal Students: " + dao.getStudentCount());

        System.out.println("Total Courses: " + getCourseCount());

        System.out.println("\n------ COURSE STATISTICS ------");

        dao.courseStatistics();

        System.out.println("================================");
    }

    public int getCourseCount() {

        String query = "SELECT COUNT(DISTINCT course) FROM students";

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
}