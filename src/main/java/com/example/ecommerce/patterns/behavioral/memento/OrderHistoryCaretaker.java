package com.example.ecommerce.patterns.behavioral.memento;

import java.util.ArrayDeque;
import java.util.Deque;

//============================================================
//MEMENTO PATTERN — the CARETAKER
//============================================================
//The caretaker holds onto mementos over time, but NEVER looks inside them or modifies them — it just stores and hands them back on request.
//This separation is what keeps saved snapshots safe from tampering.
public class OrderHistoryCaretaker {
    private Deque<OrderMemento> history = new ArrayDeque<>();

    public void backup(OrderMemento memento) { history.push(memento); }

    public OrderMemento undo() {
        if (history.isEmpty()) return null;
        return history.pop();
    }
}