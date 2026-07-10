package com.example.ecommerce.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

//============================================================
//OBSERVER PATTERN — the SUBJECT (the thing being watched)
//============================================================
//The subject keeps a list of observers and notifies ALL of them whenever something noteworthy happens. It has NO idea what each
//observer actually DOES with that notification (send email? log it? text a customer?) — that's each observer's own business.
public class OrderSubject {

    private List<OrderObserver> observers = new ArrayList<>(); //Every observer currently "subscribed" to this subject's updates

    public void subscribe(OrderObserver observer) { observers.add(observer); }     //Lets new observers subscribe at runtime — the subject doesn't need to know in advance how many observers there will be.


    public void unsubscribe(OrderObserver observer) { observers.remove(observer); }

    //Called whenever the order's status actually changes.
    //Loops through EVERY subscribed observer and notifies each one — this is the "one-to-many" broadcast that gives Observer its name.
    public void changeStatus(String orderId, String newStatus) {
        for (OrderObserver observer : observers) { observer.update(orderId, newStatus); }
    }
}