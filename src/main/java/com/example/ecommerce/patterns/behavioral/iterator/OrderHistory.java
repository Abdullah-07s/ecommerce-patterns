package com.example.ecommerce.patterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

//============================================================
//ITERATOR PATTERN
//============================================================
//Java's built-in "Iterable" interface (via implements Iterable<String>) IS the Iterator pattern, already baked into the language. By
//implementing it ourselves here, we get to use a normal for-each loop on our custom OrderHistory class — even though internally it's
//backed by a private List that the outside world never sees directly.
public class OrderHistory implements Iterable<String> {

    //Internal storage is PRIVATE — outside code can only access elements through the iterator, never directly.
    private List<String> orderIds = new ArrayList<>();

    public void addOrder(String orderId) { orderIds.add(orderId);}

    @Override //This is the method Iterable requires. It hands back an Iterator that knows how to walk through orderIds one at a time.
    public Iterator<String> iterator() { return orderIds.iterator(); } //(Here we're reusing Java's built-in List iterator internally
}