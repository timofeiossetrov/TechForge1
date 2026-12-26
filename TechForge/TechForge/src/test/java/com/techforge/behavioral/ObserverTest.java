package com.techforge.behavioral;

import com.techforge.TestData;
import com.techforge.behavioral.observer.CustomerNotifier;
import com.techforge.order.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObserverTest {

    @Test
    void subscriberReceivesUpdatesUntilUnsubscribed() {
        Order order = new Order(1, TestData.gamingComputer());
        CustomerNotifier notifier = new CustomerNotifier();
        order.subscribe(notifier);

        order.pay();
        order.unsubscribe(notifier);
        order.assemble();

        assertEquals(1, notifier.messages().size());
    }
}
