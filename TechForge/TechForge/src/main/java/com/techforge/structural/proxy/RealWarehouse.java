package com.techforge.structural.proxy;

import com.techforge.creational.builder.Computer;
import com.techforge.order.Order;
import com.techforge.structural.flyweight.ProductModelFactory;
import java.util.ArrayList;
import java.util.List;

public class RealWarehouse implements Warehouse {

    private final ProductModelFactory models;
    private int lastSerial;

    public RealWarehouse(ProductModelFactory models) {
        this.models = models;
    }

    @Override
    public List<StockUnit> reserve(Order order) {
        Computer computer = order.computer();
        List<StockUnit> units = new ArrayList<>();
        units.add(unit(computer.cpu().name(), 36));
        units.add(unit(computer.gpu().name(), 36));
        units.add(unit(computer.ram().name(), 60));
        computer.peripherals().forEach(peripheral -> units.add(unit(peripheral.name(), 12)));
        return units;
    }

    private StockUnit unit(String name, int warrantyMonths) {
        lastSerial++;
        return new StockUnit(models.get(name, warrantyMonths), String.format("TF-%05d", lastSerial));
    }
}
