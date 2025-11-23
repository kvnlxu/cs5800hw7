package org.example.q1;

import org.example.q1.dispensehandlers.*;

public class Driver {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.addSnack(new Snack("Coke", 2, 5));
        vendingMachine.addSnack(new Snack("Pepsi", 1.80, 5));
        vendingMachine.addSnack(new Snack("Cheetos", 3, 5));
        vendingMachine.addSnack(new Snack("Doritos", 3, 5));
        vendingMachine.addSnack(new Snack("KitKat", 1.50, 5));
        vendingMachine.addSnack(new Snack("Snickers", 1.30, 3));
        SnackDispenseHandler dispenseHandler = new CokeDispenseHandler(new PepsiDispenseHandler(new CheetosDispenseHandler(new DoritosDispenseHandler(new KitKatDispenseHandler(new SnickersDispenseHandler(null))))));
        vendingMachine.setDispenseHandler(dispenseHandler);
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.50);
        vendingMachine.insertMoney(1.50);
        vendingMachine.selectSnack("Cheetos");
        vendingMachine.insertMoney(5);
        for(int i = 0; i < 5; i++) {
            vendingMachine.selectSnack("Snickers");
            vendingMachine.insertMoney(1.50);
        }
    }
}
