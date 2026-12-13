package com.pluralsight.data;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DataManager {

    private BasicDataSource dataSource;

    public Connection getConnection() throws SQLException {

        if (dataSource == null || dataSource.isClosed()) {
            dataSource = new BasicDataSource();
            dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
            dataSource.setUsername("root");
            dataSource.setPassword(System.getenv("DB_PASSWORD"));
        }
        Connection connection = dataSource.getConnection();
        return connection;
    }
}
