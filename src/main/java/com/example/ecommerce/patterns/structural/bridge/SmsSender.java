package com.example.ecommerce.patterns.structural.bridge;

public class SmsSender implements MessageSender {
    @Override
    public void sendMessage(String content) { System.out.println("[SMS] " + content); }
}