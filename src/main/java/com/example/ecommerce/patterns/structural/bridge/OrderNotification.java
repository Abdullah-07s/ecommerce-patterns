package com.example.ecommerce.patterns.structural.bridge;

public class OrderNotification extends Notification {
    public OrderNotification(MessageSender sender) {
        super(sender);
    }

    @Override
    public void notifyUser(String details) { sender.sendMessage("Your order update: " + details); } //Delegates the ACTUAL sending to whichever sender was injected — this class only decides the MESSAGE CONTENT, not the channel.
}