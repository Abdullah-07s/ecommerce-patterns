package com.example.ecommerce.patterns.behavioral.observer;

//============================================================
//OBSERVER PATTERN — the observer contract
//============================================================
//Anything that wants to be notified when an order's status changes implements this interface and registers itself with the SUBJECT.
public interface OrderObserver { void update(String orderId, String newStatus); }