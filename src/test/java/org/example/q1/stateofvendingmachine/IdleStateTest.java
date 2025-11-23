package org.example.q1.stateofvendingmachine;

import org.example.q1.Snack;
import org.example.q1.VendingMachine;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class IdleStateTest {
    @Mock
    VendingMachine vendingMachine;
    @Mock
    Snack snack;

    @Test
    public void testSelectSnack() {
        IdleState idleState = new IdleState();
        Mockito.doNothing().when(vendingMachine).setState(Mockito.any());
        idleState.selectSnack(vendingMachine, snack);
        Mockito.verify(vendingMachine, Mockito.times(1)).setState(Mockito.any());
    }
}
