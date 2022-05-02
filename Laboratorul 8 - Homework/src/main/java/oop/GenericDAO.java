package oop;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public abstract class GenericDAO {
    public abstract void create() throws SQLException;
    public abstract void findByName(String name) throws SQLException;
    public abstract void findById(int id) throws SQLException;
}
