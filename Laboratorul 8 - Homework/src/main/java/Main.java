import dao.*;
import database.Database;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {

        Database.createConnection();

        System.out.println("\n" + "Continent : ");
        var continents = new ContinentDAO();
        //continents.create("Africa");
        //continents.create("Europe");
        System.out.println("findByName : " + continents.findByName("Europe"));
        System.out.println("findById : " + continents.findById(2) + "\n");

        System.out.println("Country : ");
        var country = new ContinentDAO();
        //country.create("Romania");
        //country.create("Ukraine");
        System.out.println("findByName : " + country.findByName("Romania"));
        System.out.println("findById : " + country.findById(1) + "\n");

        System.out.println("City :");
        var city = new CitiesDAO();
        //FileCSVReader.readAndInsertCapitals("C:/Users/Io/Desktop/city/concap.csv");
        System.out.println("findByName : " + city.findByName("Yaren"));
        System.out.println("findById : " + city.findById(8));
        System.out.println("distance(km) :" + city.distance("Algiers","Tirana") + "\n");

        Database.closeConnection();
    }
}
