package org.example.q1.stateofvendingmachine;

import org.example.q1.Snack;
import org.example.q1.VendingMachine;

public class WaitForMoneyState implements StateOfVendingMachine {
    private Snack snack;
    private double money;

    public WaitForMoneyState(Snack snack) {
        this.snack = snack;
        this.money = 0;
    }

    public void selectSnack(VendingMachine vendingMachine, Snack snack) {
        this.snack = snack;
    }

    public void insertMoney(VendingMachine vendingMachine, double amount) {
        this.money += amount;
        System.out.printf("%.2f inserted, total amount in machine is %.2f\n", amount, this.money);
        if (money >= snack.getPrice()) {
            vendingMachine.dispenseSnack(snack, money);
            vendingMachine.setState(new IdleState());
        }
    }
}
