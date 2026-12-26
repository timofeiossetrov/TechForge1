package com.techforge.behavioral;

import com.techforge.TestData;
import com.techforge.behavioral.command.OrderProcessor;
import com.techforge.behavioral.command.PayCommand;
import com.techforge.behavioral.command.ShipCommand;
import com.techforge.order.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandTest {

    @Test
    void commandCanBeUndone() {
        Order order = new Order(1, TestData.gamingComputer());
        OrderProcessor processor = new OrderProcessor();

        processor.execute(new PayCommand(order));

        assertTrue(processor.undoLast());
        assertEquals("новый", order.status());
        assertFalse(processor.undoLast());
    }

    @Test
    void failedCommandIsNotSavedInHistory() {
        Order order = new Order(1, TestData.gamingComputer());
        OrderProcessor processor = new OrderProcessor();

        assertThrows(IllegalStateException.class, () -> processor.execute(new ShipCommand(order)));
        assertEquals(0, processor.historySize());
    }
}
