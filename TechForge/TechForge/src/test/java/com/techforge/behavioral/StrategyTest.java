package com.techforge.behavioral;

import com.techforge.TestData;
import com.techforge.behavioral.strategy.LargeOrderDiscount;
import com.techforge.behavioral.strategy.NoDiscount;
import com.techforge.behavioral.strategy.RegularCustomerDiscount;
import com.techforge.order.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StrategyTest {

    @Test
    void discountsCalculatePrice() {
        assertEquals(1000, new NoDiscount().apply(1000));
        assertEquals(950, new RegularCustomerDiscount().apply(1000));
        assertEquals(149_999, new LargeOrderDiscount().apply(149_999));
        assertEquals(135_000, new LargeOrderDiscount().apply(150_000));
    }

    @Test
    void orderUsesSelectedStrategy() {
        Order order = new Order(1, TestData.gamingComputer());
        order.setDiscount(new RegularCustomerDiscount());

        assertEquals(160_550, order.total());
    }

    @Test
    void discountCannotChangeAfterPayment() {
        Order order = new Order(1, TestData.gamingComputer());
        order.pay();

        assertThrows(IllegalStateException.class, () -> order.setDiscount(new NoDiscount()));
    }
}
