package com.example.ecommerce.patterns.behavioral.state;

public class PaidState implements OrderState {
    @Override
    public OrderState next() { return new ShippedState(); }

    @Override
    public String getStatusName() { return "PAID"; }
}