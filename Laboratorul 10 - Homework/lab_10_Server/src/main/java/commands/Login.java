package commands;

import database.Database;
import java.sql.*;

public class Login {
    public static Integer findByName(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select id from game where name='" + name + "'")) {
            return rs.next() ? rs.getInt(1) : null;
        }
    }
}
