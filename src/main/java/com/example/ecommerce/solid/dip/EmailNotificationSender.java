package com.example.ecommerce.solid.dip;

import org.springframework.stereotype.Component;

//A concrete LOW-LEVEL implementation. Spring registers this as the bean that fulfills the NotificationSender abstraction.
@Component
public class EmailNotificationSender implements NotificationSender {
    @Override
    public String send(String message) { return "[EMAIL] " + message; }
}