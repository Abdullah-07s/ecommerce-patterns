package com.example.ecommerce.patterns.creational.prototype;

//============================================================
// PROTOTYPE PATTERN
//============================================================
//Problem this solves: sometimes creating a new object from scratch is expensive or repetitive, but we already have a very similar object sitting around. Instead of re-typing every field, we CLONE the existing object and only change what's different.
//Real use case: creating a "discounted variant" of a product without re-specifying name/category — just clone and change the price.
public class ProductPrototype implements Cloneable {
    //"implements Cloneable" is a MARKER interface — it has no methods f its own, but it tells Java "this class is allowed to be cloned." Without it, calling super.clone() below would throw CloneNotSupportedException at runtime.

    private String name;
    private double price;
    private String category;

    public ProductPrototype(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    //super.clone() performs a SHALLOW copy: it copies each field's VALUE directly
    @Override
    public ProductPrototype clone() {
        try { return (ProductPrototype) super.clone(); } 
        catch (CloneNotSupportedException e) { throw new RuntimeException(e); }
    }

    // --- Getters and setters ---
    public void setPrice(double price) { this.price = price; }
    
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
}