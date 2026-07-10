package com.example.ecommerce.patterns.behavioral.observer;

public class EmailObserver implements OrderObserver {
    @Override
    public void update(String orderId, String newStatus) { System.out.println("[EMAIL] Order " + orderId + " is now " + newStatus); }
}