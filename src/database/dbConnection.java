package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class dbConnection {

    public static Connection getConnection() {

        Properties prop = new Properties();

        try {
            FileInputStream fis =
                    new FileInputStream("config/db.properties");

            prop.load(fis);
            fis.close();

            String url = prop.getProperty("db.url");
            String username = prop.getProperty("db.username");
            String password = prop.getProperty("db.password");

            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (IOException e) {

            System.out.println("Unable to load database properties!");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return null;
    }
}