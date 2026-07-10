package com.example.ecommerce.patterns.behavioral.strategy;

public class BulkDiscountPricing implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice, int quantity) {
        double total = basePrice * quantity;
        if (quantity >= 10) { total *= 0.9; } //10% off automatically if buying 10 or more units
        return total;
    }
}