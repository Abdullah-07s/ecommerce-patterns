package com.example.ecommerce.patterns.structural.bridge;

//This is the "ABSTRACTION" side of the bridge — the notification TYPE.It doesn't implement sending itself; instead it HOLDS a reference to
//a MessageSender and DELEGATES the actual sending to it. This "has-a" relationship (instead of subclassing per channel) is the
//core trick of Bridge — it's what lets type and channel vary independently of each other.
public abstract class Notification {

    protected MessageSender sender; //A reference to whatever channel was chosen at onstruction time. Could be Email, SMS, or (later) Push, Slack, etc. WITHOUT needing new Notification subclasses for each one.

    public Notification(MessageSender sender) { this.sender = sender; }

    public abstract void notifyUser(String details); //Each concrete Notification type defines WHAT message to send; HOW it gets sent is entirely handled by "sender" above.
}