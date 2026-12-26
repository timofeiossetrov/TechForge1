package com.techforge.structural.composite;

import java.util.ArrayList;
import java.util.List;

public class ItemBundle implements CatalogItem {

    private final String name;
    private final List<CatalogItem> items = new ArrayList<>();

    public ItemBundle(String name) {
        this.name = name;
    }

    public ItemBundle add(CatalogItem item) {
        items.add(item);
        return this;
    }

    public void remove(CatalogItem item) {
        items.remove(item);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int price() {
        return items.stream().mapToInt(CatalogItem::price).sum();
    }

    @Override
    public List<String> describe(String indent) {
        List<String> lines = new ArrayList<>();
        lines.add(String.format("%s%s: %,d", indent, name, price()));
        for (CatalogItem item : items) {
            lines.addAll(item.describe(indent + "  "));
        }
        return lines;
    }
}
