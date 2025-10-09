package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConfigDB {

    public static Connection objConnection = null;

    public static Connection openConnection() {
        if (objConnection == null) {
            try {
                System.out.println("Drivers detectados por DriverManager:");
                java.util.Enumeration<java.sql.Driver> drivers = DriverManager.getDrivers();
                while (drivers.hasMoreElements()) {
                    System.out.println(" - " + drivers.nextElement());
                }
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jdbc:mysql://localhost:3306/bookingsdb";
                String user = "root";
                String password = "1234";

                objConnection = (Connection) DriverManager.getConnection(url, user, password);
            } catch (ClassNotFoundException error) {
                System.out.println("driver not install" + error.getMessage());
            } catch (SQLException error) {
                System.out.println("Error conection with the database" + error.getMessage());
            }
        }
        return objConnection;
    }

    public static void closeConnection() {
        try {
            if (objConnection != null) {
                if (!objConnection.isClosed()) {
                    objConnection.close();
                    System.out.println("Close connection");
                }
            }
        } catch (SQLException error) {
            System.out.println("Error close the conection" + error.getMessage());
        }
    }
}
