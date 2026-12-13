package com.pluralsight.models;

public class Customer {
    private int customer;
    private String firstName;
    private String lastName;

    public Customer(int customer, String firstName, String lastName) {
        this.customer = customer;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public int getCustomer() {
        return customer;
    }

    public void setCustomer(int customer) {
        this.customer = customer;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
