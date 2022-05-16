package com.example.demo.lab10.commands;

import com.example.demo.lab10.database.Database;

import java.sql.*;

public class Friend {
    public static void addFriend(String name1, String name2) throws SQLException {
        Connection con = Database.getConnection();

        try (PreparedStatement pstmt = con.prepareStatement(
                "insert into friends (FROMNAME,TONAME) values (?,?)")) {
            pstmt.setString(1, name1);
            pstmt.setString(2, name2);
            pstmt.executeUpdate();
        }
    }

    public static Integer searchFriend(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from game where name='" + name + "'")) {
            return rs.next() ? rs.getInt(1) : null;
        }
    }
}
