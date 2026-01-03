package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.entity.Product;
import com.example.demo.entity.Order;
import com.example.demo.service.EcommerceService;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
@RequestMapping("/api/ecommerce")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class EcommerceController {

    @Autowired
    private EcommerceService service;

    // ---------------- USER ----------------

    // Create user
    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return service.saveUser(user);
    }

    // Get all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // Get user by ID
    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable int id) {
        return service.getUserById(id);
    }

    // Delete user
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable int id) {
        service.deleteUser(id);
        return "User deleted successfully";
    }

    // ---------------- PRODUCT ----------------

    // Create product
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        return service.saveProduct(product);
    }

    // Get all products
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // Delete product
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // ---------------- ORDER ----------------

    // Create order
    @PostMapping("/orders")
    public Order createOrder(@RequestBody Order order) {
        return service.saveOrder(order);
    }

    // Get all orders
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return service.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/orders/{id}")
    public Order getOrderById(@PathVariable int id) {
        return service.getOrderById(id);
    }

    // Delete order
    @DeleteMapping("/orders/{id}")
    public String deleteOrder(@PathVariable int id) {
        service.deleteOrder(id);
        return "Order deleted successfully";
    }
}
