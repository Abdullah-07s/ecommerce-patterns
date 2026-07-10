package com.example.ecommerce.patterns.behavioral.interpreter;

//============================================================
//INTERPRETER PATTERN — the common expression contract
//============================================================
//Each implementation knows how to "interpret" (apply) ONE specific rule of our tiny coupon "language" against an order total.
public interface CouponExpression { double interpret(double orderTotal); } 