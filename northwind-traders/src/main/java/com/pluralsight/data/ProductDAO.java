package com.pluralsight.data;

import com.pluralsight.models.Product;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public List<Product> getProducts() throws SQLException {
        String sqlAllProducts = """
                SELECT 
                
                ProductID, 
                ProductName,
                UnitPrice,
                UnitsInStock
                
                FROM northwind.Products; """;

        BasicDataSource basicDataSource = new BasicDataSource();
        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");

        List<Product> products = null;

        try(Connection connection  = basicDataSource.getConnection() ) {
            try(PreparedStatement statement =  connection.prepareStatement(sqlAllProducts)) {
                try(ResultSet resultset = statement.executeQuery()) {
                    products = new ArrayList<>();
                    while(resultset.next()) {
                        int ProductID = resultset.getInt(1);
                        String ProductName = resultset.getString(2);
                        int UnitPrice = resultset.getInt(3);
                        int UnitsInStock = resultset.getInt(4);

                        Product product = new Product(ProductID, ProductName, UnitPrice, UnitsInStock);

                        products.add(product);

                    }

                }
            }
        }
        return products;
    }
}
