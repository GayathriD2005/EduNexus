package main;

import java.util.Scanner;
import dao.AdminDAO;

public class AdminLogin {

    public static boolean login() {

        Scanner sc = new Scanner(System.in);

        AdminDAO dao = new AdminDAO();

        int attempts = 3;

        while (attempts > 0) {

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            if (dao.validateLogin(username, password)) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome to EduNexus!");

                return true;

            } else {

                attempts--;

                System.out.println("Invalid Credentials!");
                System.out.println("Attempts remaining: " + attempts);
            }
        }

        System.out.println("Maximum login attempts exceeded!");

        return false;
    }
}