package org.example.q1;

import org.example.q1.dispensehandlers.SnackDispenseHandler;
import org.example.q1.stateofvendingmachine.StateOfVendingMachine;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class VendingMachineTest {
    @Mock
    SnackDispenseHandler dispenseHandler;
    @Mock
    StateOfVendingMachine state;

    @Test
    public void testDispenseSnack() {
        Snack snack = new Snack("test", 1.0, 5);
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.setDispenseHandler(dispenseHandler);
        Mockito.doNothing().when(dispenseHandler).handleDispense(Mockito.any(), Mockito.anyDouble());
        vendingMachine.dispenseSnack(snack, 1.0);
        Mockito.verify(dispenseHandler, Mockito.times(1)).handleDispense(snack, 1.0);
    }

    @Test
    public void testSelectSnack() {
        Snack snack = new Snack("test", 1.0, 5);
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.setState(state);
        vendingMachine.addSnack(snack);
        Mockito.doNothing().when(state).selectSnack(vendingMachine, snack);
        vendingMachine.selectSnack(snack.getName());
        Mockito.verify(state, Mockito.times(1)).selectSnack(vendingMachine, snack);
    }

    @Test
    public void testInsertMoney(){
        Snack snack = new Snack("test", 1.0, 5);
        VendingMachine vendingMachine = new VendingMachine();
        vendingMachine.setState(state);
        vendingMachine.addSnack(snack);
        Mockito.doNothing().when(state).insertMoney(vendingMachine, 1.0);
        vendingMachine.insertMoney(1.0);
        Mockito.verify(state, Mockito.times(1)).insertMoney(vendingMachine, 1.0);
    }


}
