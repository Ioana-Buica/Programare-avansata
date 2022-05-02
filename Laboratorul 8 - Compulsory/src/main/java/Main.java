import dao.ContinentDAO;
import dao.CountryDAO;
import database.Database;

import java.sql.SQLException;


public class Main {

    public static void main(String[] args) throws SQLException {

        Database.createConnection();

        var continents = new ContinentDAO();
        //continents.create("Europe");
        System.out.println(continents.findById(1));
        System.out.println(continents.findByName("Europe"));

        var countries = new CountryDAO();
        int europeId = continents.findByName("Europe");
        //countries.create("Romania", europeId);
        //countries.create("Ukraine", europeId);

        System.out.println(countries.findById(1));
        System.out.println(countries.findByName("Romania"));
        System.out.println("Print countries from the same continent: ");
        countries.printAllCountries(europeId);
        Database.getConnection().close();

    }
}
