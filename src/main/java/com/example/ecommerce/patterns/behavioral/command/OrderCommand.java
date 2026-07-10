package com.example.ecommerce.patterns.behavioral.command;

//============================================================
//COMMAND PATTERN — the common command contract
//============================================================
//Wrapping an action in an object (rather than calling a method directly) means we can store it, delay it, log it, or undo it later.
public interface OrderCommand {
    String execute();
    String undo();
}