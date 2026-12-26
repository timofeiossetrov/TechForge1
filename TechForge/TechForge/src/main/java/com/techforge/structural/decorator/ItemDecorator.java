package com.techforge.structural.decorator;

import com.techforge.structural.composite.CatalogItem;
import java.util.ArrayList;
import java.util.List;

public abstract class ItemDecorator implements CatalogItem {

    private final CatalogItem item;

    protected ItemDecorator(CatalogItem item) {
        this.item = item;
    }

    protected abstract String serviceName();

    protected abstract int servicePrice();

    @Override
    public String name() {
        return item.name() + " + " + serviceName();
    }

    @Override
    public int price() {
        return item.price() + servicePrice();
    }

    @Override
    public List<String> describe(String indent) {
        List<String> lines = new ArrayList<>(item.describe(indent));
        lines.add(String.format("%sУслуга «%s»: %,d", indent, serviceName(), servicePrice()));
        return lines;
    }
}
