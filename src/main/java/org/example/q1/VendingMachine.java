package org.example.q1;

import org.example.q1.dispensehandlers.SnackDispenseHandler;
import org.example.q1.stateofvendingmachine.IdleState;
import org.example.q1.stateofvendingmachine.StateOfVendingMachine;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private StateOfVendingMachine state;
    private SnackDispenseHandler dispenseHandler;
    private final Map<String, Snack> snacksMap;

    public VendingMachine() {
        state = new IdleState();
        snacksMap = new HashMap<String, Snack>();
    }

    public void dispenseSnack(Snack snack, double money) {
        dispenseHandler.handleDispense(snack, money);
    }

    public void selectSnack(String snackName) {
        if(snacksMap.containsKey(snackName)) {
            getState().selectSnack(this, getSnack(snackName));
        } else {
            System.out.println("Snack not found");
        }
    }

    public void insertMoney(double money) {
        getState().insertMoney(this, money);
    }

    public Snack getSnack(String snackName) {
        return snacksMap.get(snackName);
    }

    public void addSnack(Snack snack) {
        snacksMap.put(snack.getName(), snack);
    }

    public StateOfVendingMachine getState() {
        return state;
    }

    public void setState(StateOfVendingMachine state) {
        this.state = state;
    }

    public void setDispenseHandler(SnackDispenseHandler dispenseHandler) {
        this.dispenseHandler = dispenseHandler;
    }
}
