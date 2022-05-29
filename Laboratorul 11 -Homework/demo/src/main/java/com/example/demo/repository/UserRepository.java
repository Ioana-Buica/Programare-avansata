package com.example.demo.repository;

import com.example.demo.lab10.database.Database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public static List<String> getUsers() throws SQLException {
        Database.createConnection();
        Connection con = Database.getConnection();

        List<String> nameList = new ArrayList<String>();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from game where id > 0")) {

            while(rs.next()) {
                nameList.add(rs.getString(1));
            }

            Database.closeConnection();
            return nameList;
        }
    }

    public static void deleteUser(String name) throws SQLException {
        Database.createConnection();
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "delete from game where name='" + name + "'")) {

        }
        Database.closeConnection();
    }

    public static Integer searchUser(String name) throws SQLException {
        Database.createConnection();
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from game where name='" + name + "'")) {

            return rs.next() ? rs.getInt(1) : null;
        }
    }
}
