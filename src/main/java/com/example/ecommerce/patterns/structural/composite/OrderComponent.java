package com.example.ecommerce.patterns.structural.composite;

//============================================================
//COMPOSITE PATTERN — the common interface
//============================================================
//Both a SINGLE product and a BUNDLE of many products implement this SAME interface. Calling code (e.g. a shopping cart) never
//needs to check "is this one item or a bundle?" — it just calls getPrice()/getDescription() and gets the right answer either way.
public interface OrderComponent {
    double getPrice();
    String getDescription();
}