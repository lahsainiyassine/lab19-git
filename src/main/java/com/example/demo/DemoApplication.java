package com.example.demo;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) { SpringApplication.run(DemoApplication.class, args); }
}

@Entity @Table(name = "users")
class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    public User() {}
    public User(String name) { this.name = name; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

@Entity @Table(name = "products")
class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String label;
    private double price;
    public Product() {}
    public Product(String label, double price) { this.label = label; this.price = price; }
    public Long getId() { return id; }
    public String getLabel() { return label; }
    public double getPrice() { return price; }
}

interface UserRepository extends JpaRepository<User, Long> {}
interface ProductRepository extends JpaRepository<Product, Long> {}

@RestController
class ApiController {
    private final UserRepository users;
    private final ProductRepository products;
    ApiController(UserRepository users, ProductRepository products) { this.users = users; this.products = products; }
    @GetMapping("/users") public List<User> getUsers() { return users.findAll(); }
    @PostMapping("/users") public User addUser(@RequestBody User u) { return users.save(u); }
    @GetMapping("/products") public List<Product> getProducts() { return products.findAll(); }
    @PostMapping("/products") public Product addProduct(@RequestBody Product p) { return products.save(p); }
}
