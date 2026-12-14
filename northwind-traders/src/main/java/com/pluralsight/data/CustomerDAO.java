package com.pluralsight.data;

import com.pluralsight.models.Customer;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

public class CustomerDAO {
    public List<Customer> getCustomers() throws Exception{
        String AllCustomers = """
                    SELECT
                    ContactName,
                    CompanyName,
                    City,
                    Country,
                    Phone
                    FROM customers
                    ORDER BY Country ASC;
                    """;
        BasicDataSource basicDataSource = new BasicDataSource();
        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<Customer> customers = null;
        try (Connection connection = basicDataSource.getConnection()) {
            try(PreparedStatement statement = connection.prepareStatement(AllCustomers)) {
                try (ResultSet resultSet = statement.executeQuery()) {
                    customers = new ArrayList<>();
                    while (resultSet.next()) {
                        String ContactName = resultSet.getString(1);
                        String CompanyName = resultSet.getString(2);
                        String City = resultSet.getString(3);
                        String Country = resultSet.getString(4);
                        String Phone =  resultSet.getString(5);

                        Customer customer = new Customer(ContactName, CompanyName, City, Country, Phone);
                        customers.add(customer);
                    }

                }
            }
        }return customers;

    }
}
