package com.example.ecommerce.solid.srp;

//============================================================
//SINGLE RESPONSIBILITY PRINCIPLE
//============================================================
//This class has EXACTLY one job: calculating an order's total including tax. It doesn't know how to print, doesn't know how to
//save to a database — if tax rules change, THIS is the only class that needs editing.
public class OrderTotalCalculator {
    public double calculateTotal(double subtotal) {
        double taxRate = 0.10; 
        return subtotal + (subtotal * taxRate);
    }
}