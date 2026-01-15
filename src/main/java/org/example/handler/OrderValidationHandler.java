package org.example.handler;

import org.example.Order;

public abstract class OrderValidationHandler {

    private OrderValidationHandler next;

    public OrderValidationHandler setNext(OrderValidationHandler next) {
        this.next = next;
        return next;
    }

    public boolean validate(Order order) {
        if (!handleOrder(order)) return false;
        return next == null || next.validate(order);
    }

    protected abstract boolean handleOrder(Order order);
}
