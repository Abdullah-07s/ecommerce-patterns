package com.example.ecommerce.patterns.creational.abstractfactory;

//The second "product" interface in this family. In Abstract Factory, we always have MULTIPLE related product interfaces that get created TOGETHER as a matching set.
public interface Packaging {
    String packItem(String orderId);
}