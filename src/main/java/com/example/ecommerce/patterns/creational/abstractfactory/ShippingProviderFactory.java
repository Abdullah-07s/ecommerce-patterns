package com.example.ecommerce.patterns.creational.abstractfactory;

//============================================================
//ABSTRACT FACTORY — the factory INTERFACE
//============================================================
//Unlike Factory Method (which creates ONE type of object), this factory promises to create a whole FAMILY of related objects: 
// a shipping method AND its matching packaging. This guarantees the two objects it returns are always compatible with each other
public interface ShippingProviderFactory {
    ShippingMethod createShippingMethod();
    Packaging createPackaging();
}