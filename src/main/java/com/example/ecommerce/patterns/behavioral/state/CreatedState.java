package com.example.ecommerce.patterns.behavioral.state;

public class CreatedState implements OrderState {
    @Override
    public OrderState next() { return new PaidState(); } //From CREATED, the only valid next step is PAID

    @Override
    public String getStatusName() {  return "CREATED"; }
}