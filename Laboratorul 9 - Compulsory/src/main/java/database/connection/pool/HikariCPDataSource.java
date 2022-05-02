package database.connection.pool;

import com.zaxxer.hikari.*;

import java.sql.Connection;
import java.sql.SQLException;

import java.time.Duration;

public class HikariCPDataSource {

    private static HikariDataSource dataSource;

    private static HikariConfig getHikariConfig() {

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl("jdbc:oracle:thin:@localhost:1521:XE");
        config.setUsername("IP_DATABASE");
        config.setPassword("IP_DATABASE");

        config.setPoolName("MysqlPool-1");
        config.setMaximumPoolSize(2);
        config.setConnectionTimeout(Duration.ofSeconds(30).toMillis());
        config.setIdleTimeout(Duration.ofMinutes(2).toMillis());

        config.addDataSourceProperty("cachePrepStmts", "true");
        config.addDataSourceProperty("prepStmtCacheSize", "250");
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");

        return config;
    }

    //Call the get connection method
    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }

    //Get the DataSource. If not available create the new one
    private static HikariDataSource getDataSource() {
        if (null == dataSource) {
            System.out.println("No DataSource is available. We will create a new one.");
            createDataSource();
        }
        return dataSource;
    }

    //To create a DataSource and assigning it to variable dataSource
    private static void createDataSource() {
        HikariConfig hikariConfig = getHikariConfig();
        System.out.println("Configuration is ready.");
        HikariDataSource hikariDataSource = new HikariDataSource(hikariConfig);
        dataSource = hikariDataSource;
    }
    private HikariCPDataSource(){}
}
