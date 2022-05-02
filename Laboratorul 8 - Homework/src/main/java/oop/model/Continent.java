package oop.model;

import database.Database;
import oop.GenericDAO;

import java.sql.*;

public class Continent extends GenericDAO {
    public String name;

    public Continent(String name) {
        this.name = name;
    }
    public Continent() {
    }

    // getters
    public String getName() {
        return name;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void create() throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from continents")) {
            rs.next();
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into continents (id,name) values (?,?)")) {
                pstmt.setInt(1,rs.getInt(1)+1);
                pstmt.setString(2, name);
                pstmt.executeUpdate();
            }
        }
    }

    @Override
    public void findByName(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select id from continents where name='" + name + "'")) {
            rs.next();
            int id = rs.getInt(1);
            System.out.println(id);
        }
    }

    @Override
    public void findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from continents where id='" + id + "'")) {
            rs.next();
            var continent = new Continent(rs.getString(1));
            System.out.println(continent);
        }
    }

    @Override
    public String toString() {
        return "Continent{" +
                "name='" + name + '\'' +
                '}';
    }
}
