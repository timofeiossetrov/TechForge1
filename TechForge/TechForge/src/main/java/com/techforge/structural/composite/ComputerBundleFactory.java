package com.techforge.structural.composite;

import com.techforge.creational.builder.Computer;
import com.techforge.creational.factorymethod.Peripheral;

public class ComputerBundleFactory {

    public CatalogItem create(Computer computer) {
        ItemBundle systemUnit = new ItemBundle("Системный блок")
                .add(new SingleItem(computer.cpu().name(), computer.cpu().price()))
                .add(new SingleItem(computer.gpu().name(), computer.gpu().price()))
                .add(new SingleItem(computer.ram().name(), computer.ram().price()));

        ItemBundle result = new ItemBundle(computer.model()).add(systemUnit);
        for (Peripheral peripheral : computer.peripherals()) {
            result.add(new SingleItem(peripheral.name(), peripheral.price()));
        }
        return result;
    }
}
