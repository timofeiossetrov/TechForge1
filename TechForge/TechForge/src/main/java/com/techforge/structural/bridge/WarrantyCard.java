package com.techforge.structural.bridge;

import com.techforge.order.Order;
import com.techforge.structural.proxy.StockUnit;
import java.util.List;

public class WarrantyCard extends OrderDocument {

    private final Order order;
    private final List<StockUnit> units;

    public WarrantyCard(DocumentRenderer renderer, Order order, List<StockUnit> units) {
        super(renderer);
        this.order = order;
        this.units = List.copyOf(units);
    }

    @Override
    protected String title() {
        return "Гарантийный талон, заказ №" + order.number();
    }

    @Override
    protected List<String> lines() {
        return units.stream().map(StockUnit::describe).toList();
    }
}
