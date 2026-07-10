package com.example.ecommerce.patterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;

//============================================================
//COMMAND PATTERN — the INVOKER
//============================================================
//The invoker doesn't know or care WHAT a command actually does (place order? cancel order?) — it just knows how to run commands
//and keep a HISTORY of them, which is what makes undo possible.
public class OrderInvoker {

    //A "stack" (last-in-first-out) of executed commands.ArrayDeque is Java's recommended stack implementation.
    private Deque<OrderCommand> history = new ArrayDeque<>();

    public String runCommand(OrderCommand command) {
        String result = command.execute();
        history.push(command);
        return result;
    }

    public String undoLastCommand() {
        if (history.isEmpty()) { return "Nothing to undo"; }
        //Pop = remove and return the MOST RECENTLY executed command
        OrderCommand lastCommand = history.pop();
        return lastCommand.undo();
    }
}