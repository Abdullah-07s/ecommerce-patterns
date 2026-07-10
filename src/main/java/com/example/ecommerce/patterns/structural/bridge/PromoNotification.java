package com.example.ecommerce.patterns.structural.bridge;

public class PromoNotification extends Notification {
    public PromoNotification(MessageSender sender) {super(sender); }

    @Override
    public void notifyUser(String details) { sender.sendMessage("New promo just for you: " + details); }
}