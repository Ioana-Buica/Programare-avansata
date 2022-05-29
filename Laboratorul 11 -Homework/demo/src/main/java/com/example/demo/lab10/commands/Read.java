package com.example.demo.lab10.commands;

import com.example.demo.lab10.database.Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Read {
    public static String readMessage(String name) throws SQLException {

        Connection con = Database.getConnection();
        StringBuilder allMessages = new StringBuilder();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select mess from messagetable where toname='" + name + "'")) {

            while(rs.next()) {
                allMessages.append(rs.getString(1));
                allMessages.append("  ");
            }

            System.out.println(allMessages);
            return allMessages.toString();
        }
    }

    public static void deleteMessage(String name) throws SQLException {

        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "delete from messagetable where toname='" + name + "'")) {

        }
    }
}
