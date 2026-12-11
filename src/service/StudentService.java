package service;

import dao.StudentDAO;
import model.Student;

public class StudentService {

    public boolean validateStudentName(String name) {

        return name != null && name.trim().matches("[a-zA-Z ]+");
    }

    public boolean validateAge(int age) {

        return age >= 16 && age <= 100;
    }

    public boolean validateEmail(String email) {

        return email != null &&
               email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public boolean validatePhone(String phone) {

        return phone != null && phone.matches("[0-9]{10}");
    }
    

    public boolean registerStudent(Student student) {

        if (!validateStudentName(student.getStudentName())) {
            System.out.println("Invalid student name!");
            return false;
        }

        if (!validateAge(student.getAge())) {
            System.out.println("Invalid age!");
            return false;
        }

        if (!validateEmail(student.getEmail())) {
            System.out.println("Invalid email!");
            return false;
        }

        if (!validatePhone(student.getPhone())) {
            System.out.println("Invalid phone number!");
            return false;
        }

        StudentDAO dao = new StudentDAO();

        return dao.addStudent(student);
    }
}