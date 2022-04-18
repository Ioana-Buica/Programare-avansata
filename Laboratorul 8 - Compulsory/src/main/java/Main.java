import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {
        Database.createConnection();

        var continents = new ContinentDAO();
        continents.create("Europe");
        Database.getConnection().commit();

        System.out.println(continents.findByName("Europe"));
        //System.out.println(continents.findById(1));

        Connection conn = Database.getConnection();
        System.out.println(conn);

        Database.closeConnection();
    }
}
