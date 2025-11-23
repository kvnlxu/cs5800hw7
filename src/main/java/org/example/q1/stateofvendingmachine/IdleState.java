package org.example.q1.stateofvendingmachine;

import org.example.q1.Snack;
import org.example.q1.VendingMachine;

public class IdleState implements StateOfVendingMachine{

    public void selectSnack(VendingMachine vendingMachine, Snack snack) {
        System.out.println(snack.getName() + " selected");
        vendingMachine.setState(new WaitForMoneyState(snack));
    }

    public void insertMoney(VendingMachine vendingMachine, double amount) {
        //do nothing
    }
}
