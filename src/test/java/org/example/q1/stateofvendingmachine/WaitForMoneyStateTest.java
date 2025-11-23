package org.example.q1.stateofvendingmachine;

import org.example.q1.Snack;
import org.example.q1.VendingMachine;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class WaitForMoneyStateTest {
    @Mock
    VendingMachine vendingMachine;
    @Mock
    Snack snack;

    @Test
    public void testInsertMoney() {
        WaitForMoneyState state = new WaitForMoneyState(snack);
        double snackPrice = 2.0;
        Mockito.doNothing().when(vendingMachine).setState(Mockito.any());
        Mockito.doNothing().when(vendingMachine).dispenseSnack(Mockito.any(), Mockito.anyDouble());
        Mockito.when(snack.getPrice()).thenReturn(snackPrice);
        state.insertMoney(vendingMachine, 1.99);
        Mockito.verify(vendingMachine, Mockito.times(0)).setState(Mockito.any());
        state.insertMoney(vendingMachine, 2.00);
        Mockito.verify(vendingMachine, Mockito.times(1)).setState(Mockito.any());
    }
}
