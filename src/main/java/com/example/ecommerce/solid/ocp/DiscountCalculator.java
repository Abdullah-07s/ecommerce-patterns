package com.example.ecommerce.solid.ocp;

//This class is "closed for modification" — it NEVER changes no matter how many new DiscountRule implementations get added later, because
//it only depends on the DiscountRule INTERFACE, not any concrete class.
public class DiscountCalculator {
    public double calculateFinalPrice(double orderTotal, DiscountRule rule) { return rule.apply(orderTotal); }
}