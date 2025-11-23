package org.example.q1.dispensehandlers;

import org.example.q1.Snack;

public class SnickersDispenseHandler extends SnackDispenseHandler{

    public SnickersDispenseHandler(SnackDispenseHandler next) {
        super(next);
    }

    public void handleDispense(Snack snack, double money) {
        if(snack.getName().equals("Snickers")) {
            if(snack.getQuantity() > 0) {
                snack.setQuantity(snack.getQuantity() - 1);
                System.out.printf("Dispensing %s. Your change is $%.2f\n", snack.getName(), money - snack.getPrice());
            } else {
                System.out.printf("No %s available. Dispensing money $%.2f\n", snack.getName(), money);
            }
        } else {
            super.handleDispense(snack, money);
        }
    }
}
