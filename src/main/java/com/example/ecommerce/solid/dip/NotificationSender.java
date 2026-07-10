package com.example.ecommerce.solid.dip;

//The ABSTRACTION that high-level code depends on — NOT a concrete email/SMS class directly.
public interface NotificationSender { String send(String message); }