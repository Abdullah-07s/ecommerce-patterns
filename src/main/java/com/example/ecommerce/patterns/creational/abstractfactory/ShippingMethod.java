package com.example.ecommerce.patterns.creational.abstractfactory;

//One of the two "product" interfaces in this family.
public interface ShippingMethod {
    String ship(String orderId);
}