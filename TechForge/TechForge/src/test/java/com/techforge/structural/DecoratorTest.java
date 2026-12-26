package com.techforge.structural;

import com.techforge.structural.composite.CatalogItem;
import com.techforge.structural.composite.SingleItem;
import com.techforge.structural.decorator.ExtendedWarranty;
import com.techforge.structural.decorator.HomeDelivery;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DecoratorTest {

    @Test
    void decoratorsAddServicePrices() {
        CatalogItem item = new HomeDelivery(new ExtendedWarranty(new SingleItem("ПК", 1000)));

        assertEquals(7400, item.price());
    }
}
