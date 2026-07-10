package com.example.ecommerce.patterns.behavioral.interpreter;

//Represents a rule like "10% off" in our coupon language
public class PercentageOffExpression implements CouponExpression {
    private double percentage;

    public PercentageOffExpression(double percentage) { this.percentage = percentage; }

    @Override
    public double interpret(double orderTotal) { return orderTotal - (orderTotal * percentage / 100); }
}