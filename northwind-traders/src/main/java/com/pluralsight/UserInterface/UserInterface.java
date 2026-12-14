package com.pluralsight.UserInterface;
import com.pluralsight.data.CustomerDAO;
import com.pluralsight.data.ProductDAO;
import com.pluralsight.models.Customer;
import com.pluralsight.models.Product;

import java.util.List;

public class UserInterface {

    public void menu() {

        while (true) {
            System.out.println("What do you want to do?");
            System.out.println("1) Display all products");
            System.out.println("2) Display all customers ");
            System.out.println("0) Exit ");

            int choice = Console.promptForInt("Enter your choice (1, 2, 0) ");
            switch (choice) {
                case 1: ProductlistView(); break;
                case 2: CompanyList(); break;
                case 0: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid Selection");
            }

        }
    }

    public void start() {
        ProductDAO productDAO = new ProductDAO();
        try {
            List<Product> myProducts = productDAO.getProducts();
            myProducts.forEach(System.out::println);
        } catch (Exception e) {
            System.out.print("There was an error" + e.getMessage())   ;
        }
    }
    public void ProductlistView() {
        ProductDAO productDAO = new ProductDAO();
        try {
            List<Product>  listProduct = productDAO.getProducts();

            System.out.printf("%-5s %-20s %25s %10s%n",
                    "ID", "Product Name", "Price", "Stock");

            System.out.println("----- ------------------------------------- ----------  --------");
            for (Product product : productDAO.getProducts()) {
                System.out.printf("%-5d %-35s %10.2f %8d%n",
                        product.getProductID(),
                        product.getProductName(),
                        product.getUnitPrice(),
                        product.getUnitsInStock());
            }
        } catch (Exception e) {
            System.out.print("There was an error" + e.getMessage());
        }
    }
    public void CompanyList() {
        CustomerDAO customerDAO = new CustomerDAO();
        try {
            List<Customer> customers = customerDAO.getCustomers();
            System.out.printf("%-25s %-40s %-20s %-15s %-25s%n",
                    "Contact Name", "Company Name", "City","Country", "Phone");
            System.out.println("-".repeat(25) + " " +
                    "-".repeat(40) + " " +
                    "-".repeat(20) + " " +
                    "-".repeat(15) + " " +
                    "-".repeat(20));
            for (Customer customer : customerDAO.getCustomers()) {
                System.out.printf("%-25s %-40s %-20s %-15s %-25s%n",
                        customer.getContactName(),
                        customer.getCompanyName(),
                        customer.getCity(),
                        customer.getCountry(),
                        customer.getPhone());
            }
        } catch (Exception e) {
            System.out.print("There was an error" + e.getMessage());
        }
    }
    public boolean isValidChoice(int choice) {
        return choice == 1 || choice == 2 || choice == 0;
    }

}
