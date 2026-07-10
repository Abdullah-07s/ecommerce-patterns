package com.example.ecommerce.patterns.structural.decorator;

//Common contract: anything that "is an order" exposes cost + description. Both the base order AND every decorator implement this SAME interface.
public interface Order {
    double getCost();
    String getDescription();
}