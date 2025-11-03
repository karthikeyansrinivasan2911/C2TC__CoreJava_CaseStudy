package com.tnsif.onlineshopping.entities;

import java.util.List;

public class Order {
    private static int idCounter = 1;
    private int orderId;
    private Customer customer;
    private List<ProductQuantityPair> items;
    private String status;

    public Order(Customer customer, List<ProductQuantityPair> items) {
        this.orderId = idCounter++;
        this.customer = customer;
        this.items = items;
        this.status = "Pending";
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<ProductQuantityPair> getItems() { return items; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(
            "Order ID: " + orderId + ", Customer: " + customer.getUsername() + ", Status: " + status + "\n"
        );
        for (ProductQuantityPair pqp : items) {
            sb.append("  Product: ").append(pqp.getProduct().getName())
              .append(", Quantity: ").append(pqp.getQuantity()).append("\n");
        }
        return sb.toString();
    }
}