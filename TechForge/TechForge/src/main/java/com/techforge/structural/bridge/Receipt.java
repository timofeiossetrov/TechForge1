package com.techforge.structural.bridge;

import com.techforge.order.Order;
import com.techforge.structural.composite.CatalogItem;
import java.util.ArrayList;
import java.util.List;

public class Receipt extends OrderDocument {

    private final Order order;
    private final CatalogItem item;

    public Receipt(DocumentRenderer renderer, Order order, CatalogItem item) {
        super(renderer);
        this.order = order;
        this.item = item;
    }

    @Override
    protected String title() {
        return "Чек по заказу №" + order.number();
    }

    @Override
    protected List<String> lines() {
        List<String> lines = new ArrayList<>(item.describe(""));
        lines.add("Скидка на компьютер: " + order.discount().title());
        lines.add(String.format("К оплате: %,d", order.total()));
        return lines;
    }
}
