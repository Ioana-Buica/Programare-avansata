import java.sql.*;

public class CountryDAO {
    public void create(String name, int id) throws SQLException {
        Connection con = Database.getConnection();

        var continents = new ContinentDAO();
        String nameContinent = continents.findById(id);
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from countries")) {
            // System.out.println(rs.next() ? rs.getInt(1) : null);
            rs.next();
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into countries (id,name,code,CONTINENT) values (?,?,?,?)")) {
                pstmt.setInt(1,rs.getInt(1)+1);
                pstmt.setString(2, name);
                pstmt.setInt(3,id);
                pstmt.setString(4,nameContinent);
                pstmt.executeUpdate();
            }
        }

    }
    public Integer findByName(String name) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select id from countries where name='" + name + "'")) {
            return rs.next() ? rs.getInt(1) : null;
        }
    }

    public String findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from countries where id='" + id + "'")) {
            return rs.next() ? rs.getString(1) : null;
        }
    }

    public void printAllCountries(int continentId) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from countries where code='" + continentId + "'")) {
             while (rs.next()){
                 System.out.println(rs.getString(2));
             }
        }
    }
}
