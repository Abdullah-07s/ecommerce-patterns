package com.example.ecommerce.solid.ocp;

public class SeasonalDiscount implements DiscountRule {
    @Override
    public double apply(double orderTotal) { return orderTotal * 0.85;  } //15% off during a sale season
}