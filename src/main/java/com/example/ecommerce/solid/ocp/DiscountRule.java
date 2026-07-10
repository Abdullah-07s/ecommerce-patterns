package com.example.ecommerce.solid.ocp;

//Common contract every discount rule must follow. NEW discount types just implement this — they NEVER require editing existing rules or the calculator that uses them.
public interface DiscountRule { double apply(double orderTotal); }