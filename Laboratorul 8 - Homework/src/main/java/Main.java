import dao.*;
import database.Database;
import oop.model.*;

import java.sql.SQLException;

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
        System.out.println("distance(km) :" + city.distance("Algiers") + "\n");

        Database.closeConnection();
    }
}
