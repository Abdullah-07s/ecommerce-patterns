package com.example.ecommerce.solid.ocp;

//Adding THIS class is the whole point of OCP: we invented a brand-new discount type WITHOUT touching NoDiscount, SeasonalDiscount, or
//DiscountCalculator below. If we need a "BlackFridayDiscount" next month, we just add another file exactly like this one.
public class LoyaltyDiscount implements DiscountRule {
    @Override
    public double apply(double orderTotal) { return orderTotal * 0.90; } //10% off for loyal customers
}