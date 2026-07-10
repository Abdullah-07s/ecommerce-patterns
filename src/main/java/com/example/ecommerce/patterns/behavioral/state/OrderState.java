package com.example.ecommerce.patterns.behavioral.state;

//============================================================
//STATE PATTERN — the state contract
//============================================================
//Every possible order status implements this SAME interface, but each one decides DIFFERENTLY what happens when you try to advance it —
public interface OrderState {
    OrderState next();      //what state comes after this one
    String getStatusName();
}