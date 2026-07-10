package com.example.ecommerce.patterns.creational.factorymethod;

//============================================================
//FACTORY METHOD PATTERN — Step 1: the PRODUCT interface
//============================================================
//This interface defines WHAT every payment method must be able to do, without saying HOW. Each concrete payment type below will provide its own "how."
public interface PaymentMethod {
    String process(double amount);
}