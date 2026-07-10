package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete product #2 for the "Local" family
public class LocalPackaging implements Packaging {
    @Override
    public String packItem(String orderId) { return "Order " + orderId + " packed in standard box"; }
}