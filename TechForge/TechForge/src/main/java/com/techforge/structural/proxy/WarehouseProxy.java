package com.techforge.structural.proxy;

import com.techforge.behavioral.state.PaidState;
import com.techforge.creational.singleton.AuditLog;
import com.techforge.order.Order;
import com.techforge.structural.flyweight.ProductModelFactory;
import java.util.List;

public class WarehouseProxy implements Warehouse {

    private final ProductModelFactory models;
    private RealWarehouse warehouse;

    public WarehouseProxy(ProductModelFactory models) {
        this.models = models;
    }

    @Override
    public List<StockUnit> reserve(Order order) {
        if (!(order.state() instanceof PaidState)) {
            throw new IllegalStateException("Склад выдаёт товар только по оплаченным заказам");
        }
        if (warehouse == null) {
            warehouse = new RealWarehouse(models);
        }
        AuditLog.getInstance().record("Склад: резерв по заказу №" + order.number());
        return warehouse.reserve(order);
    }

    public boolean isLoaded() {
        return warehouse != null;
    }
}
