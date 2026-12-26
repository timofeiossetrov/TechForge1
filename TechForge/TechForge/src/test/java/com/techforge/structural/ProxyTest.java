package com.techforge.structural;

import com.techforge.TestData;
import com.techforge.order.Order;
import com.techforge.structural.flyweight.ProductModelFactory;
import com.techforge.structural.proxy.WarehouseProxy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProxyTest {

    @Test
    void warehouseIsProtectedAndLoadedLazily() {
        WarehouseProxy warehouse = new WarehouseProxy(new ProductModelFactory());
        Order order = new Order(1, TestData.gamingComputer());

        assertThrows(IllegalStateException.class, () -> warehouse.reserve(order));
        assertFalse(warehouse.isLoaded());

        order.pay();

        assertEquals(3, warehouse.reserve(order).size());
        assertTrue(warehouse.isLoaded());
    }
}
