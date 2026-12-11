package main;

public class TestAdmin {

    public static void main(String[] args) {

        boolean result = AdminLogin.login();

        if (result) {
            System.out.println("Access Granted!");
        } else {
            System.out.println("Access Denied!");
        }
    }
}