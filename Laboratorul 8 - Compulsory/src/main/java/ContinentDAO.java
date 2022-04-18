import java.sql.*;

public class ContinentDAO {
    public void create(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from continents")) {
           // System.out.println(rs.next() ? rs.getInt(1) : null);
            rs.next();
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into continents (id,name) values (?,?)")) {
                pstmt.setInt(1,rs.getInt(1)+1);
                pstmt.setString(2, name);
                pstmt.executeUpdate();
            }
        }
    }
    public Integer findByName(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select id from continents where name='" + name + "'")) {
            return rs.next() ? rs.getInt(1) : null;
        }
    }

    public String findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from continents where id='" + id + "'")) {
            return rs.next() ? rs.getString(1) : null;
        }
    }
}
