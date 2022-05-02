package dao;
import database.Database;
import java.sql.*;

public class CitiesDAO {
    // vedem care este id-ul max. din database (ca sa nu avem acelasi id de mai multe ori)
    // si adugam tara cu id = maxId + 1
    public void create(String countryName, String name,
                       int capital,
                       float latitude, float longitude) throws SQLException {

        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from cities")) {

            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into cities (id,country,name,capital,latitude,longitude) " +
                            "values (?,?,?,?,?,?)")) {
                rs.next();

                pstmt.setInt(1, rs.getInt(1)+1);
                pstmt.setString(2, countryName);
                pstmt.setString(3, name);
                pstmt.setInt(4, capital);
                pstmt.setFloat(5, latitude);
                pstmt.setFloat(6, longitude);

                pstmt.executeUpdate();
            }
        }

    }

    public Integer findByName(String name) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select id from cities where name='" + name + "'")) {
            return rs.next() ? rs.getInt(1) : null;
        }
    }
    public String findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from cities where id='" + id + "'")) {
            return rs.next() ? rs.getString(1) : null;
        }
    }

    // using the ‘Haversine’ formula
    // Distance calculated in km
    public long distance(String city1, String city2) throws SQLException {
        Connection con = Database.getConnection();
        float latitude1, latitude2, longitude1, longitude2;

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select latitude,longitude from cities where name ='" + city1 + "'")) {

            rs.next();
            latitude1 = rs.getFloat(1);
            longitude1 = rs.getFloat(2);
        }

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select latitude,longitude from cities where name ='" + city2 + "'")) {

            rs.next();
            latitude2 = rs.getFloat(1);
            longitude2 = rs.getFloat(2);
        }

        double radiusEarth = 6371; // Radius of the earth in km
        double distanceLat = deg2rad(latitude2 - latitude1);
        double distanceLon = deg2rad(longitude2 - longitude1);

        // Haversine formula:
        double a =
                Math.sin(distanceLat/2) * Math.sin(distanceLat/2) +
                        Math.cos(deg2rad(latitude1)) * Math.cos(deg2rad(latitude2)) *
                                Math.sin(distanceLon/2) * Math.sin(distanceLon/2)
                ;
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a)) ;

        double distance  = radiusEarth * c;
        return Math.round(distance);
    }

    // The deg2rad() function converts a degree value to a radian value.
    private double deg2rad(float deg) {
        return deg * (Math.PI/180);
    }
}