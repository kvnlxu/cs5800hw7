package org.example.q1.stateofvendingmachine;

import org.example.q1.Snack;
import org.example.q1.VendingMachine;

public interface StateOfVendingMachine {
    void selectSnack(VendingMachine vendingMachine, Snack snack);
    void insertMoney(VendingMachine vendingMachine, double amount);
}
