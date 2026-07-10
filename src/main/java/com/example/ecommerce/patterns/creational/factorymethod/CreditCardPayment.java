package com.example.ecommerce.patterns.creational.factorymethod;

//One CONCRETE implementation of PaymentMethod.
public class CreditCardPayment implements PaymentMethod {
    @Override
    public String process(double amount) { return "Processed $" + amount + " via Credit Card"; }
}