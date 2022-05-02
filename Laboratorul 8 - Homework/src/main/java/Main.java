import database.Database;
import database.connection.pool.HikariCPDataSource;
import oop.model.*;
import file.reader.FileCSVReader;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) throws SQLException {

        Database.createConnection();

        System.out.println("\n" + "Continent : ");
        var continents = new Continent();
        //continents.setName("Africa");
        //continents.create();

        //continents.setName("Europe");
        //continents.create();

        //continents.setName("Asia");
        //continents.create();
        continents.findByName("Europe");
        continents.findById(2);

        System.out.println("\n" + "Country : ");
        var country = new Country();
        //country.setName("Romania");
        //country.setContinentId(2);
        //country.setContinentName("Europe");
        // country.create();

        //country.setName("Ukraine");
        //country.setContinentId(2);
        //country.setContinentName("Europe");
        // country.create();

        //country.setName("Albania");
        //country.setContinentId(2);
        //country.setContinentName("Europe");
        // country.create();
        country.findByName("Romania");
        country.findById(1);

        System.out.println("\n" + "City :");
        var city = new City("Romania","Iasi",0,47.17f,27.57f);
        //city.create();
        //FileCSVReader.readAndInsertCapitals("C:/Users/Io/Desktop/city/concap.csv");
        city.findByName("Yaren");
        city.findById(8);
        System.out.println("distance(km) :" + city.distance("Bucharest") + "\n");

        Database.closeConnection();
        System.out.println("\n" + "Hikari Connection Pool :");

        System.out.println("-- Open connection 1 --");
        Connection con = HikariCPDataSource.getConnection();

        System.out.println("-- Connection 1 running script --");
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from cities")) {
            rs.next();
            System.out.println(rs.getInt(1));
        }
        System.out.println("-- Open connection 2 --");
        Connection con1 = HikariCPDataSource.getConnection();

        System.out.println("-- Close connection 1 --");
        con.close();

        System.out.println("-- Open connection 3 --");
        Connection con2 = HikariCPDataSource.getConnection();

        System.out.println("-- Connection 2 running script --");
        try (Statement stmt = con1.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from cities")) {
            rs.next();
            System.out.println(rs.getInt(1));
        }

        //con.close();
        System.out.println("-- Close connection 2 --");
        con1.close();

        System.out.println("-- Close connection 3 --");
        con2.close();

    }
}
