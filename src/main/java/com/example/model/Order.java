package com.example.ecommerce.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private double totalAmount;

    // We default this to "CREATED" so every new Order starts in a known,  valid state. Later, the State pattern (in the Behavioral phase) will  use this exact field to model the order's lifecycle:  CREATED -> PAID -> SHIPPED -> DELIVERED.
    private String status = "CREATED";

    //@ManyToMany because one Order can contain many Products
    @ManyToMany
    // @JoinTable tells Hibernate to create a THIRD table ("order_products") just to store the relationships (order_id, product_id pairs)
    @JoinTable(
        name = "order_products",
        joinColumns = @JoinColumn(name = "order_id"),          //FK pointing back to this Order
        inverseJoinColumns = @JoinColumn(name = "product_id")   //FK pointing to each Product
    )
    private List<Product> products = new ArrayList<>();
    //Initializing with "new ArrayList<>()" immediately avoids NullPointerException if someone calls getProducts().add(...) before Hibernate has populated this field.

    public Order() {} // required by JPA, same reason as in Product

    public Order(String customerName) { this.customerName = customerName; }

    // --- Getters and setters ---
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public double getTotalAmount() { return totalAmount; }

    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    
    public void setStatus(String status) { this.status = status; }
    public List<Product> getProducts() { return products; }
}