package com.example.ecommerce.patterns.behavioral.visitor;

//============================================================
//VISITOR PATTERN — the ELEMENT being visited
//============================================================
//This class "accepts" visitors and lets THEM decide what operation to perform on it, rather than implementing every possible operation (tax, discount, shipping cost...) as its own methods internally.
public class VisitableProduct {
    private String name;
    private double price;
    private String category;

    public VisitableProduct(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    
    //The "accept" method hands control over to whichever visitor is passed in — this is the hook that makes new operations pluggable from OUTSIDE this class.
    public double accept(ProductVisitor visitor) { return visitor.visit(this); }

    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getName() { return name; }
}