package com.example.ecommerce.patterns.structural.decorator;

public class ExpressShippingDecorator extends OrderDecorator {
    public ExpressShippingDecorator(Order order) { super(order); }

    @Override
    public double getCost() { return wrappedOrder.getCost() + 8.0; }

    @Override
    public String getDescription() { return wrappedOrder.getDescription() + " + Express Shipping"; }
}