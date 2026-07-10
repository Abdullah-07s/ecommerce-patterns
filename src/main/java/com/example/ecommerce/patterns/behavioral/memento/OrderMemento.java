package com.example.ecommerce.patterns.behavioral.memento;

//============================================================
//MEMENTO PATTERN — the "snapshot" object
//============================================================
//This class stores a captured state. Its fields are private with NO setters — once created, a memento is a frozen, read-only snapshot.
//Only OrderOriginator (the class that created it) can meaningfully use its contents to restore state.
public class OrderMemento {
    private final String status;
    private final double total;

    //Package-private constructor — only classes in this same package (OrderOriginator) are meant to create these.
    OrderMemento(String status, double total) {
        this.status = status;
        this.total = total;
    }

    //package-private getters — intentionally NOT public
    String getStatus() { return status; } 
    double getTotal() { return total; } 
}