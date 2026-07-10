package com.example.ecommerce.patterns.behavioral.state;

//============================================================
//STATE PATTERN — the CONTEXT
//============================================================
//This holds a REFERENCE to whatever state the order is currently in.It doesn't contain the transition LOGIC itself — it just delegates
//"advance()" calls to the current state object, which knows what comes next. This is what makes State different from a plain
// "status" string field — behavior actually lives IN the state objects.
public class OrderStateContext {
    private OrderState currentState;

    public OrderStateContext() { this.currentState = new CreatedState(); } //Every order starts in the CREATED state

    public String advance() {
        currentState = currentState.next();
        return "Order advanced to: " + currentState.getStatusName();
    }

    public String getCurrentStatus() { return currentState.getStatusName(); }
}