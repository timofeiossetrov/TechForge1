package com.techforge.structural.composite;

import java.util.List;

public class SingleItem implements CatalogItem {

    private final String name;
    private final int price;

    public SingleItem(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int price() {
        return price;
    }

    @Override
    public List<String> describe(String indent) {
        return List.of(String.format("%s%s: %,d", indent, name, price));
    }
}
