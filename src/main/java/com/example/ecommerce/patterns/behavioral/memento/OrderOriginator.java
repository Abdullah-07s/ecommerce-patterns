package com.example.ecommerce.patterns.behavioral.memento;

//============================================================
//MEMENTO PATTERN — the ORIGINATOR (the object whose state we save)
//============================================================
//This is the "real" object with changing state over time.
public class OrderOriginator {
    private String status = "CREATED";
    private double total = 0;

    public void setStatus(String status) { this.status = status; }
    public void setTotal(double total) { this.total = total; }
    public String getStatus() { return status; }
    public double getTotal() { return total; }

    //Creates a SNAPSHOT of the current state, wrapped in a memento object
    public OrderMemento save() { return new OrderMemento(status, total); }

    //Restores state FROM a previously saved memento
    public void restore(OrderMemento memento) {
        this.status = memento.getStatus();
        this.total = memento.getTotal();
    }
}