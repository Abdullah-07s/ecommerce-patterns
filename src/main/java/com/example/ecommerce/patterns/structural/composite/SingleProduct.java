package com.example.ecommerce.patterns.structural.composite;

// The "LEAF" node — a single, indivisible item. Leaves have no children.
public class SingleProduct implements OrderComponent {
    private String name;
    private double price;

    public SingleProduct(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() { return price; }

    @Override
    public String getDescription() { return name; }
}