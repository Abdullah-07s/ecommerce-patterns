package com.example.ecommerce.patterns.behavioral.strategy;

public class RegularPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice, int quantity) { return basePrice * quantity; } //No discount at all
}