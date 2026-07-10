package com.example.ecommerce.patterns.structural.bridge;

//This is the "IMPLEMENTATION" side of the bridge — the delivery CHANNEL.only knows how to send raw text somewhere.
public interface MessageSender { void sendMessage(String content); }