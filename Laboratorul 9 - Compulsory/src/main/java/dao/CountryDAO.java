package dao;
import database.Database;
import java.sql.*;

public class CountryDAO {
    // vedem care este id-ul max. din database (ca sa nu avem acelasi id de mai multe ori)
    // si adugam tara cu id = maxId + 1
    // primim id-ul unui continent, asa ca-l cautam in database
    // pt. ai afla numele, pe care il vom introduce in coloana continent
    public void create(String name, int continentId) throws SQLException {
        Connection con = Database.getConnection();

        var continents = new CountryDAO();
        String nameContinent = continents.findById(continentId);

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from countries")) {
            rs.next();
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into countries (id,name,code,CONTINENT) values (?,?,?,?)")) {

                pstmt.setInt(1,rs.getInt(1)+1);
                pstmt.setString(2, name);
                pstmt.setInt(3,continentId);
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
