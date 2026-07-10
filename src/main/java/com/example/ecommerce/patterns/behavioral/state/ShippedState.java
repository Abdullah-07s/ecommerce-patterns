package com.example.ecommerce.patterns.behavioral.state;

public class ShippedState implements OrderState {
    @Override
    public OrderState next() { return this; } //SHIPPED is our final state there's nowhere further to go, so we just return itself.

    @Override
    public String getStatusName() { return "SHIPPED"; }
}