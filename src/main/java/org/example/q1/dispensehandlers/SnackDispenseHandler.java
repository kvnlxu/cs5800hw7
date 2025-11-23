package org.example.q1.dispensehandlers;

import org.example.q1.Snack;

public abstract class SnackDispenseHandler {
    private SnackDispenseHandler next;

    public SnackDispenseHandler(SnackDispenseHandler next) {
        this.next = next;
    }

    public void setNext(SnackDispenseHandler next) {
        this.next = next;
    }

    public void handleDispense(Snack snack, double money) {
        if(next != null) {
            next.handleDispense(snack, money);
        } else {
            throw new UnsupportedOperationException("No valid handler for this operation");
        }
    }
}
