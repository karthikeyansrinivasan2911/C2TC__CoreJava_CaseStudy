package com.tnsif.onlineshopping.services;

import com.tnsif.onlineshopping.entities.*;
import java.util.*;

public class OrderService {
    private static List<Order> orders = new ArrayList<>();

    public void placeOrder(Customer customer) {
        List<ProductQuantityPair> orderItems = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : customer.getShoppingCart().getItems().entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            if (p.getStockQuantity() >= qty) {
                p.setStockQuantity(p.getStockQuantity() - qty);
                orderItems.add(new ProductQuantityPair(p, qty));
            }
        }
        Order order = new Order(customer, orderItems);
        orders.add(order);
        customer.getOrders().add(order);
        customer.getShoppingCart().clearCart();
    }

    public List<Order> getAllOrders() { return orders; }

    public void updateOrderStatus(int orderId, String status) {
        for (Order o : orders)
            if (o.getOrderId() == orderId)
                o.setStatus(status);
    }

    public List<Order> getOrdersByCustomer(int customerId) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders)
            if (o.getCustomer().getUserId() == customerId)
                result.add(o);
        return result;
    }
}