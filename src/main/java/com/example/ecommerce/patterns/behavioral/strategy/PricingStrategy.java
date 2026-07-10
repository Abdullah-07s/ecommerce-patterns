package com.example.ecommerce.patterns.behavioral.strategy;

//Contract every pricing algorithm must follow
public interface PricingStrategy { double calculatePrice(double basePrice, int quantity); }