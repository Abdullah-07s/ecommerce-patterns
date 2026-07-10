package com.example.ecommerce.patterns.behavioral.interpreter;

//Represents a rule like "$20 off" in our coupon language
public class FlatOffExpression implements CouponExpression {
    private double flatAmount;

    public FlatOffExpression(double flatAmount) { this.flatAmount = flatAmount; }

    @Override
    public double interpret(double orderTotal) { return Math.max(0, orderTotal - flatAmount); } //Math.max ensures the total never goes negative if the flat discount is bigger than the order itself
}