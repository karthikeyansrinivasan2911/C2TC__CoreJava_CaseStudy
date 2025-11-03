package com.tnsif.onlineshopping.application;

// Program to demonstrate Online Shopping Application

import java.util.Scanner;
import com.tnsif.onlineshopping.entities.*;
import com.tnsif.onlineshopping.services.*;

public class OnlineShopping {

    private static ProductService productService = new ProductService();
    private static CustomerService customerService = new CustomerService();
    private static OrderService orderService = new OrderService();
    private static AdminService adminService = new AdminService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n==== Online Shopping Application ====");
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> adminModule(scanner);
                case 2 -> customerModule(scanner);
                case 3 -> System.out.println("Exiting Application...");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3);
        scanner.close();
    }

    // ---------------------- ADMIN MODULE ----------------------
    private static void adminModule(Scanner scanner) {
        int adminChoice;
        do {
            System.out.println("\n----- Admin Menu -----");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");
            adminChoice = scanner.nextInt();

            switch (adminChoice) {
                case 1 -> addProduct(scanner);
                case 2 -> removeProduct(scanner);
                case 3 -> viewProducts();
                case 4 -> createAdmin(scanner);
                case 5 -> viewAdmins();
                case 6 -> updateOrderStatus(scanner);
                case 7 -> viewOrders();
                case 8 -> System.out.println("Exiting Admin Menu...");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (adminChoice != 8);
    }

    // ---------------------- CUSTOMER MODULE ----------------------
    private static void customerModule(Scanner scanner) {
        int customerChoice;
        do {
            System.out.println("\n----- Customer Menu -----");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");
            customerChoice = scanner.nextInt();

            switch (customerChoice) {
                case 1 -> createCustomer(scanner);
                case 2 -> viewCustomers();
                case 3 -> placeOrder(scanner);
                case 4 -> viewCustomerOrders(scanner);
                case 5 -> viewProducts();
                case 6 -> System.out.println("Exiting Customer Menu...");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (customerChoice != 6);
    }

    // ---------------------- ADMIN FUNCTIONS ----------------------
    private static void addProduct(Scanner scanner) {
        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Product Price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter Stock Quantity: ");
        int stockQuantity = scanner.nextInt();

        Product product = new Product(productId, name, price, stockQuantity);
        productService.addProduct(product);
        System.out.println("✅ Product added successfully!");
    }

    private static void removeProduct(Scanner scanner) {
        System.out.print("Enter Product ID to remove: ");
        int productId = scanner.nextInt();
        productService.removeProduct(productId);
        System.out.println("🗑 Product removed successfully!");
    }

    private static void viewProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : productService.getAllProducts()) {
            System.out.println(p);
        }
    }

    private static void createAdmin(Scanner scanner) {
        System.out.print("Enter Admin ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        Admin admin = new Admin(id, username, email);
        adminService.addAdmin(admin);
        System.out.println("✅ Admin created successfully!");
    }

    private static void viewAdmins() {
        System.out.println("\nList of Admins:");
        for (Admin admin : adminService.getAllAdmins()) {
            System.out.println(admin);
        }
    }

    private static void updateOrderStatus(Scanner scanner) {
        System.out.print("Enter Order ID: ");
        int orderId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new status (Pending/Completed/Delivered/Cancelled): ");
        String status = scanner.nextLine();

        orderService.updateOrderStatus(orderId, status);
        System.out.println("✅ Order status updated successfully!");
    }

    private static void viewOrders() {
        System.out.println("\nAll Orders:");
        for (Order order : orderService.getAllOrders()) {
            System.out.println(order);
        }
    }

    // ---------------------- CUSTOMER FUNCTIONS ----------------------
    private static void createCustomer(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        Customer customer = new Customer(id, username, email, address);
        customerService.addCustomer(customer);
        System.out.println("✅ Customer created successfully!");
    }

    private static void viewCustomers() {
        System.out.println("\nList of Customers:");
        for (Customer c : customerService.getAllCustomers()) {
            System.out.println(c);
        }
    }

    private static void placeOrder(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        int customerId = scanner.nextInt();
        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        int productId;
        do {
            System.out.print("Enter Product ID to add (or -1 to complete): ");
            productId = scanner.nextInt();
            if (productId == -1) break;
            Product product = productService.getProductById(productId);
            if (product != null) {
                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt();
                customer.getShoppingCart().addProduct(product, qty);
            } else {
                System.out.println("⚠️ Invalid product ID!");
            }
        } while (true);

        orderService.placeOrder(customer);
        System.out.println("🛒 Order placed successfully!");
    }

    private static void viewCustomerOrders(Scanner scanner) {
        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        System.out.println("\nOrders of Customer ID: " + id);
        for (Order order : orderService.getOrdersByCustomer(id)) {
            System.out.println(order);
        }
    }
}