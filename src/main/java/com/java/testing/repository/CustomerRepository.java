package com.java.testing.repository;

import com.java.testing.model.Customer;

import java.util.List;

public class CustomerRepository {
    List<Customer> customers;
    public CustomerRepository(List<Customer> customers) {
        this.customers = customers;
    }
}
