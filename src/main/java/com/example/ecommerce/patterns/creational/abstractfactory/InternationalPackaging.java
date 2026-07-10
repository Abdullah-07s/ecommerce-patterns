package com.example.ecommerce.patterns.creational.abstractfactory;

//Concrete product #2 for the "International" family
public class InternationalPackaging implements Packaging {
    @Override
    public String packItem(String orderId) {
        return "Order " + orderId + " packed in reinforced customs-safe crate";
    }
}