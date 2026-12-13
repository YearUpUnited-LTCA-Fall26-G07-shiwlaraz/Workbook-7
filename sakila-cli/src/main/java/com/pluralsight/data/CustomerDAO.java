package com.pluralsight.data;

import com.pluralsight.models.Customer;
import com.pluralsight.models.Film;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    public List<Customer> getCustomers() {
        String sql = """
                SELECT
                customer_id,
                first_name,
                last_name
                FROM customer;
                """;

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<Customer> customers = null;
        try(Connection connection  = basicDataSource.getConnection() ){
            try(PreparedStatement statement =  connection.prepareStatement(sql)){
                try(ResultSet resultset = statement.executeQuery()) {
                    customers = new ArrayList<>();
                    while(resultset.next()){
                        int customer = resultset.getInt(1);
                        String firstName = resultset.getString(2);
                        String lastName = resultset.getString(3);

                        Customer customer1 = new Customer(customer, firstName, lastName);

                        customers.add(customer1);

                    }

                }
            }
            return customers;
        }
    }
}
