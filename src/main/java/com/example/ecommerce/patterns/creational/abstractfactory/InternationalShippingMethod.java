package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete product #1 for the "International" family
public class InternationalShippingMethod implements ShippingMethod {
    @Override
    public String ship(String orderId) { return "Order " + orderId + " shipped via International Freight"; }
}