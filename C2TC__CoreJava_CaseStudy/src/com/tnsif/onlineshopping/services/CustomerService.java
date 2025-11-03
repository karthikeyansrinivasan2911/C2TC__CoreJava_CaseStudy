package com.tnsif.onlineshopping.services;

import com.tnsif.onlineshopping.entities.Customer;
import java.util.*;

public class CustomerService {
    private static List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer c) { customers.add(c); }
    public List<Customer> getAllCustomers() { return customers; }

    public Customer getCustomerById(int id) {
        for (Customer c : customers)
            if (c.getUserId() == id) return c;
        return null;
    }
}