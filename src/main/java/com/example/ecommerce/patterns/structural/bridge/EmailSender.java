package com.example.ecommerce.patterns.structural.bridge;

public class EmailSender implements MessageSender {
    @Override
    public void sendMessage(String content) { System.out.println("[EMAIL] " + content); }
}