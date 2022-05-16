package com.example.demo.lab10.commands;

import com.example.demo.lab10.database.Database;

import java.sql.*;

public class Register {

    // find the max id in the database
    // add the name with the id = maxId + 1 in the database
    public static void create(String name) throws SQLException {
        Database.createConnection();
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from game")) {
            rs.next();
            int id = 1;
            if(rs.getInt(1)+1 > 1){
                id = rs.getInt(1)+1;
            }
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into game (id,name) values (?,?)")) {
                pstmt.setInt(1,id);
                pstmt.setString(2, name);
                pstmt.executeUpdate();
            }
        }
        Database.closeConnection();
    }
}
