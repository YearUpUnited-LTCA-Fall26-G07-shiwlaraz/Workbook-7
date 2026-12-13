package com.pluralsight.UserInterface;
import com.pluralsight.ProductDAO;
import com.pluralsight.models.Product;

import java.util.List;

public class UserInterface {
    public void start() {
        ProductDAO productDAO = new ProductDAO();
        try {
            List<Product> myProducts = productDAO.getProducts();
            myProducts.forEach(System.out::println);
        } catch (Exception e) {
            System.out.print("There was an error" + e.getMessage())   ;
        }
    }
}
