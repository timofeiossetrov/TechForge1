package com.techforge.structural;

import com.techforge.structural.flyweight.ProductModelFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class FlyweightTest {

    @Test
    void equalModelsAreShared() {
        ProductModelFactory factory = new ProductModelFactory();

        assertSame(factory.get("CPU", 36), factory.get("CPU", 36));
        assertEquals(1, factory.size());
    }
}
