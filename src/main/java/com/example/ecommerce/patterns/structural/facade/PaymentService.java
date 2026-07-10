package com.example.ecommerce.patterns.structural.facade;

public class PaymentService {
    public boolean charge(double amount) {
        System.out.println("Charging $" + amount);
        return true;
    }
}