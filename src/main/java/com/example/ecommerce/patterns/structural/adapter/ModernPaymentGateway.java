package com.example.ecommerce.patterns.structural.adapter;

//This is the INTERFACE our app is designed around — clean, modern, uses a "double" for money like the rest of our codebase does.
//Any payment gateway we plug into our app must implement THIS.
public interface ModernPaymentGateway {
    String pay(double amount);
}