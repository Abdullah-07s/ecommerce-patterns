package com.example.ecommerce.model;

import jakarta.persistence.*;

@Entity //@Entity tells Hibernate: "this class maps to a database table.Without this annotation, Spring would treat Product as a plain Java object with no connection to the database at all..
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    //@GeneratedValue tells Hibernate HOW to generate new IDs automatically.
    //IDENTITY means: "let MySQL's AUTO_INCREMENT handle it" — we never set this value ourselves, the database assigns it when a row is inserted.

    private String name;
    private double price;

    private String category;

    //JPA/Hibernate REQUIRES a no-argument constructor.
    //This is because Hibernate creates objects internally via reflection (it calls "new Product()" then fills in fields one by one) — if this constructor is missing, your app will crash at startup.
    public Product() {}

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // --- Getters and setters ---
    public Long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }
}