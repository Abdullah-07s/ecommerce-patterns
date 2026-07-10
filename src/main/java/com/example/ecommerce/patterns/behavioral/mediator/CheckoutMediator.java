package com.example.ecommerce.patterns.behavioral.mediator;

//============================================================
//MEDIATOR PATTERN — the mediator contract
//============================================================
//This defines HOW components notify the mediator of events.Components don't call each other directly — they only ever
//talk to the mediator, and the mediator decides what happens next.
public interface CheckoutMediator {void notify(Object sender, String event); }