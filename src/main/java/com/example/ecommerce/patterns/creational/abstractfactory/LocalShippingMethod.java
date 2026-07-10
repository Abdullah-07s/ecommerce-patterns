package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete product #1 for the "Local" family
public class LocalShippingMethod implements ShippingMethod {
    @Override
    public String ship(String orderId) { return "Order " + orderId + " shipped via Local Courier"; }
}