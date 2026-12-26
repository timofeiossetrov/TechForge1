package com.techforge.structural;

import com.techforge.TestData;
import com.techforge.behavioral.template.GamingAssembly;
import com.techforge.order.Order;
import com.techforge.structural.adapter.BankTerminalAdapter;
import com.techforge.structural.adapter.LegacyBankTerminal;
import com.techforge.structural.bridge.PlainTextRenderer;
import com.techforge.structural.decorator.HomeDelivery;
import com.techforge.structural.facade.StoreFacade;
import com.techforge.structural.flyweight.ProductModelFactory;
import com.techforge.structural.proxy.WarehouseProxy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FacadeTest {

    @Test
    void purchaseShipsOrderAndCannotBeRepeated() {
        StoreFacade store = new StoreFacade(
                new BankTerminalAdapter(new LegacyBankTerminal()),
                new WarehouseProxy(new ProductModelFactory()),
                new PlainTextRenderer());
        Order order = new Order(1, TestData.gamingComputer());

        store.purchase(order, new GamingAssembly(), HomeDelivery::new);

        assertEquals("отправлен", order.status());
        assertEquals(170_500, order.total());
        assertThrows(IllegalStateException.class,
                () -> store.purchase(order, new GamingAssembly(), item -> item));
    }
}
