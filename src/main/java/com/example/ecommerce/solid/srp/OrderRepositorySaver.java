package com.example.ecommerce.solid.srp;

//A SEPARATE class responsible ONLY for persistence concerns.
//If we later swap MySQL for MongoDB, only THIS file changes — calculation and printing logic are completely unaffected.
public class OrderRepositorySaver {
    public String save(double total) {
        return "Saved order with total $" + total + " to database";
    }
}