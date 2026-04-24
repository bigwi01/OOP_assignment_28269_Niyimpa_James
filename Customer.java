package com.bankkigali.loan;

public class Customer {

    private String id;
    private String name;
    private String nationalId;
    private String phone;

    public Customer(String id, String name, String nationalId, String phone) {
        this.id = id;
        this.name = name;
        this.nationalId = nationalId;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "CustomerID=" + id + ", Name=" + name +", NationalID=" + nationalId + ", Phone=" + phone;
    }
}