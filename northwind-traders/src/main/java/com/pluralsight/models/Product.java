package com.pluralsight.models;

public class Product {
    private int ProductID;
    private String ProductName;
    private double UnitPrice;
    private int UnitsInStock;

    public Product(int productID, String productName, double unitPrice, int unitsInStock) {
        ProductID = productID;
        ProductName = productName;
        UnitPrice = unitPrice;
        UnitsInStock = unitsInStock;
    }


    public int getProductID() {
        return ProductID;
    }

    public void setProductID(int productID) {
        ProductID = productID;
    }

    public String getProductName() {
        return ProductName;
    }

    public void setProductName(String productName) {
        ProductName = productName;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        UnitPrice = unitPrice;
    }

    public int getUnitsInStock() {
        return UnitsInStock;
    }

    public void setUnitsInStock(int unitsInStock) {
        UnitsInStock = unitsInStock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "ProductID=" + ProductID +
                ", ProductName='" + ProductName + '\'' +
                ", UnitPrice=" + UnitPrice +
                ", UnitsInStock=" + UnitsInStock +
                '}';
    }
}
