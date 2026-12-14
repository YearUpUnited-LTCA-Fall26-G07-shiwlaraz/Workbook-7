package com.pluralsight.models;

public class Customer {
    private String ContactName;
    private String CompanyName;
    private String City;
    private String Country;
    private String Phone;

    public Customer(String contactName, String companyName, String city, String country, String phone) {
        ContactName = contactName;
        CompanyName = companyName;
        City = city;
        Country = country;
        Phone = phone;
    }

    public String getContactName() {
        return ContactName;
    }

    public void setContactName(String contactName) {
        ContactName = contactName;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(String companyName) {
        CompanyName = companyName;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {
        Phone = phone;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "ContactName='" + ContactName + '\'' +
                ", CompanyName='" + CompanyName + '\'' +
                ", City='" + City + '\'' +
                ", Country='" + Country + '\'' +
                ", Phone=" + Phone +
                '}';
    }
}
