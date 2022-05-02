package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String url = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String user = "IP_DATABASE";
    private static final String pass = "IP_DATABASE";

    private static Connection connection = null;

    private Database() {
    }
    public static Connection getConnection() {
        return connection;
    }
    public static void createConnection() {

        try {
            connection = DriverManager.getConnection(url, user, pass);
            connection.setAutoCommit(false);
            System.out.println("Connected to Oracle!");

        } catch (SQLException e) {
            System.out.println("Error at connecting to Oracle!");
            e.printStackTrace();
        }
    }
    public static void closeConnection() {
        if(connection != null) {
            try {
                connection.close();
                connection = null;
                System.out.println("Disconnected from Oracle");
            } catch (SQLException e) {
                System.out.println("Error at closing the connection!");
                e.printStackTrace();
            }
        }
    }

}
