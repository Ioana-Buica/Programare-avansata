package com.example.demo.lab10.commands;

import com.example.demo.lab10.database.Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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
