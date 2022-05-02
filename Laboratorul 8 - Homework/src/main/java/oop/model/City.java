package oop.model;

import database.Database;
import oop.GenericDAO;

import java.sql.*;

public class City extends GenericDAO {

    private String countryName;
    private String name;
    private int capital;
    private float latitude;
    private float longitude;

    public City(String countryName, String name, int capital, float latitude, float longitude) {
        this.countryName = countryName;
        this.name = name;
        this.capital = capital;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    public City() {
    }

    // getters
    public String getCountryName() {
        return countryName;
    }
    public String getName() {
        return name;
    }
    public int getCapital() {
        return capital;
    }
    public float getLatitude() {
        return latitude;
    }
    public float getLongitude() {
        return longitude;
    }

    // setters
    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setCapital(int capital) {
        this.capital = capital;
    }
    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }
    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    @Override
    public void create() throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select max(id) from cities")) {

            try (PreparedStatement pstmt = con.prepareStatement(
                    "insert into cities (id,country,name,capital,latitude,longitude) " +
                            "values (?,?,?,?,?,?)")) {
                rs.next();

                pstmt.setInt(1, rs.getInt(1)+1);
                pstmt.setString(2, countryName);
                pstmt.setString(3, name);
                pstmt.setInt(4, capital);
                pstmt.setFloat(5, latitude);
                pstmt.setFloat(6, longitude);

                pstmt.executeUpdate();
            }
        }
    }

    @Override
    public void findByName(String name) throws SQLException {
        Connection con = Database.getConnection();

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from cities where name='" + name + "'")) {

             rs.next();
             // country, name, capital, latitude, longitude
             var cityResult = new City(rs.getString(2),rs.getString(3),
                    rs.getInt(4),
                    rs.getFloat(5), rs.getFloat(6));
             System.out.println(cityResult);
        }
    }

    @Override
    public void findById(int id) throws SQLException {
        Connection con = Database.getConnection();
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select * from cities where id='" + id + "'")) {
             rs.next();
             // country, name, capital, latitude, longitude
             var cityResult = new City(rs.getString(2),rs.getString(3),
                                        rs.getInt(4),
                                        rs.getFloat(5), rs.getFloat(6));
             System.out.println(cityResult);
        }
    }

    // using the ‘Haversine’ formula
    // Distance calculated in km
    public long distance(String city) throws SQLException {
        Connection con = Database.getConnection();

        float latitude1, longitude1;

        float longitude2 = this.longitude;
        float latitude2 = this.latitude;

        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                     "select latitude,longitude from cities where name ='" + city + "'")) {

            rs.next();
            latitude1 = rs.getFloat(1);
            longitude1 = rs.getFloat(2);
        }

        double radiusEarth = 6371; // Radius of the earth in km
        double distanceLat = deg2rad(latitude2 - latitude1);
        double distanceLon = deg2rad(longitude2 - longitude1);

        // Haversine formula:
        double a =
                Math.sin(distanceLat/2) * Math.sin(distanceLat/2) +
                        Math.cos(deg2rad(latitude1)) * Math.cos(deg2rad(latitude2)) *
                                Math.sin(distanceLon/2) * Math.sin(distanceLon/2)
                ;
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a)) ;

        double distance  = radiusEarth * c;
        return Math.round(distance);
    }

    // The deg2rad() function converts a degree value to a radian value.
    private double deg2rad(float deg) {
        return deg * (Math.PI/180);
    }

    @Override
    public String toString() {
        return "City{" +
                "country='" + countryName + '\'' +
                ", name='" + name + '\'' +
                ", capital=" + capital +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
