package com.techforge.behavioral;

import com.techforge.TestData;
import com.techforge.order.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StateTest {

    @Test
    void orderPassesAllStages() {
        Order order = new Order(1, TestData.gamingComputer());

        order.pay();
        order.assemble();
        order.ship();
        order.deliver();

        assertEquals("вручён", order.status());
    }

    @Test
    void unpaidOrderCannotBeShipped() {
        Order order = new Order(1, TestData.gamingComputer());

        assertThrows(IllegalStateException.class, order::ship);
        assertEquals("новый", order.status());
    }
}
