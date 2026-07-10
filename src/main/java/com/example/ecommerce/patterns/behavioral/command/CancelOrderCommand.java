package com.example.ecommerce.patterns.behavioral.command;

public class CancelOrderCommand implements OrderCommand {
    private String orderId;

    public CancelOrderCommand(String orderId) { this.orderId = orderId; }

    @Override
    public String execute() { return "Order " + orderId + " cancelled"; }

    @Override
    public String undo() { return "Order " + orderId + " cancellation UNDONE (restored)"; }
}