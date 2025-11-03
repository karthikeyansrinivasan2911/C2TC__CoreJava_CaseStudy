package com.tnsif.onlineshopping.services;

//package services;

import com.tnsif.onlineshopping.entities.Product;
import java.util.*;

public class ProductService {
    private static List<Product> products = new ArrayList<>();

    public void addProduct(Product product) { products.add(product); }
    public void removeProduct(int id) { products.removeIf(p -> p.getProductId() == id); }
    public List<Product> getAllProducts() { return products; }

    public Product getProductById(int id) {
        for (Product p : products)
            if (p.getProductId() == id) return p;
        return null;
    }
}