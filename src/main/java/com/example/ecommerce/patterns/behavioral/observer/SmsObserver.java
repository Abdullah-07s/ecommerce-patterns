package com.example.ecommerce.patterns.behavioral.observer;

public class SmsObserver implements OrderObserver {
    @Override
    public void update(String orderId, String newStatus) { System.out.println("[SMS] Order " + orderId + " is now " + newStatus); }
}