package oop.model;

import dao.CountryDAO;
import database.Database;
import oop.GenericDAO;

import java.sql.*;

public class Country extends GenericDAO {
    public String name;
    public int continentId;
    public String continentName;

    public Country(String name, int continentId) {
        this.name = name;
        this.continentId = continentId;

        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select name from countries where id='" + continentId + "'")) {
            rs.next();
            continentName = rs.getString(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Country(String name, int continentId, String continentName) {
        this.name = name;
        this.continentId = continentId;
        this.continentName = continentName;
    }
    public Country() {
    }

    // getters
    public String getName() {
        return name;
    }
    public int getContinentId() {
        return continentId;
    }
    public String getContinentName() {
        return continentName;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }
    public void setContinentId(int continentId) {
        this.continentId = continentId;
    }
    public void setContinentName(String continentName) {
        this.continentName = continentName;
    }

    @Override
    public void create() throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from countries")) {
            rs.next();
            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into countries (id,name,code,CONTINENT) values (?,?,?,?)")) {

                pstmt.setInt(1,rs.getInt(1)+1);
                pstmt.setString(2, name);
                pstmt.setInt(3,continentId);
                pstmt.setString(4,continentName);
                pstmt.executeUpdate();
            }
        }
    }

    @Override
    public void findByName(String name) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from countries where name='" + name + "'")) {
            rs.next();
            var country = new Country(rs.getString(2), rs.getInt(3),rs.getString(4));
            System.out.println(country);
        }
    }

    @Override
    public void findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from countries where id='" + id + "'")) {
            rs.next();
            var country = new Country(rs.getString(2), rs.getInt(3),rs.getString(4));
            System.out.println(country);
        }
    }

    @Override
    public String toString() {
        return "Country{" +
                "name='" + name + '\'' +
                ", continentId=" + continentId +
                ", continentName='" + continentName + '\'' +
                '}';
    }
}
