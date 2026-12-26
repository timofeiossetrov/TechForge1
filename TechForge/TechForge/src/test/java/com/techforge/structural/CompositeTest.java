package com.techforge.structural;

import com.techforge.structural.composite.ItemBundle;
import com.techforge.structural.composite.SingleItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CompositeTest {

    @Test
    void bundlePriceIncludesNestedItems() {
        ItemBundle inner = new ItemBundle("Блок").add(new SingleItem("CPU", 100));
        ItemBundle outer = new ItemBundle("ПК").add(inner).add(new SingleItem("Мышь", 50));

        assertEquals(150, outer.price());
        assertEquals(4, outer.describe("").size());
    }
}
