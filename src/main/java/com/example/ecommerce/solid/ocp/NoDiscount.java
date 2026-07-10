package com.example.ecommerce.solid.ocp;

public class NoDiscount implements DiscountRule {
    @Override
    public double apply(double orderTotal) { return orderTotal; }
}