package com.example.ecommerce.patterns.behavioral.strategy;

//The context holds whichever pricing strategy was chosen, and delegates the actual math to it — swap strategies without ever touching this class's code.
public class PricingContext {
    private PricingStrategy strategy;

    public PricingContext(PricingStrategy strategy) { this.strategy = strategy; }

    public void setStrategy(PricingStrategy strategy) { this.strategy = strategy; }

    public double calculate(double basePrice, int quantity) { return strategy.calculatePrice(basePrice, quantity); }
}