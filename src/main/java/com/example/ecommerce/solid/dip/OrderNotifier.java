package com.example.ecommerce.solid.dip;

import org.springframework.stereotype.Service;

//This is HIGH-LEVEL business logic.It depends ONLY on the NotificationSender INTERFACE — never on EmailNotificationSender
//directly. If we later add a "SmsNotificationSender" or "PushNotificationSender" and want to switch, Spring swaps the
//injected bean and THIS class needs ZERO code changes.
@Service
public class OrderNotifier {
    private final NotificationSender sender;

    //Constructor injection — Spring automatically provides whichever NotificationSender implementation is registered as a bean.
    public OrderNotifier(NotificationSender sender) { this.sender = sender; }

    public String notifyOrderPlaced(String orderId) { return sender.send("Your order " + orderId + " has been placed!"); }
}