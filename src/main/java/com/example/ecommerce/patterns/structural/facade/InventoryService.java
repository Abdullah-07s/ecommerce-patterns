package com.example.ecommerce.patterns.structural.facade;

//One of several SUBSYSTEMS involved in checkout. Each subsystem is independent and doesn't know the others exist.
public class InventoryService {
    public boolean reserveStock(String productName) {
        System.out.println("Reserving stock for: " + productName);
        return true; //pretend it's always in stock for this demo
    }
}