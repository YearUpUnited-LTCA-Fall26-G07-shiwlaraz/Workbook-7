package com.pluralsight;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/northwind";
        String username = "root";
        String password = "YOUR_PASSWORD";

        try (Connection connection = DriverManager.getConnection(
                url, username, password)) {

            System.out.println("Connected to Northwind successfully!");

        } catch (SQLException e) {

            System.out.println("Connection failed!");
            System.out.println(e.getMessage());
        }
    }
}