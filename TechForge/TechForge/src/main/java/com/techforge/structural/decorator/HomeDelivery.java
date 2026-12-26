package com.techforge.structural.decorator;

import com.techforge.structural.composite.CatalogItem;

public class HomeDelivery extends ItemDecorator {

    public HomeDelivery(CatalogItem item) {
        super(item);
    }

    @Override
    protected String serviceName() {
        return "доставка на дом";
    }

    @Override
    protected int servicePrice() {
        return 1500;
    }
}
