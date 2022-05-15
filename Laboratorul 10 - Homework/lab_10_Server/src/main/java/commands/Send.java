package commands;

import database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Send {

    public static void addMessage(String name1, String name2, String message) throws SQLException {
        Connection con = Database.getConnection();

        try (PreparedStatement pstmt = con.prepareStatement(
                "insert into MESSAGETABLE (FROMNAME, TONAME, MESS) values (?,?,?)")) {
            pstmt.setString(1, name1);
            pstmt.setString(2, name2);
            pstmt.setString(3, message);
            pstmt.executeUpdate();
        }
    }

    public static List<String> searchFriends(String name) throws SQLException {
        Connection con = Database.getConnection();

        List<String> nameList = new ArrayList<String>();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select FROMNAME from friends where toname='" + name + "'")) {

            while(rs.next()) {
                nameList.add(rs.getString(1));
            }
            return nameList;
        }
    }
}
