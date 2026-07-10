package com.example.ecommerce.patterns.structural.decorator;

//The "core" object we'll wrap with optional feature decorators.
public class BasicOrder implements Order {
    private double baseCost;

    public BasicOrder(double baseCost) { this.baseCost = baseCost; }

    @Override
    public double getCost() { return baseCost; }

    @Override
    public String getDescription() { return "Order"; }
}