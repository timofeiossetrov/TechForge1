package com.techforge.creational.builder;

import com.techforge.creational.abstractfactory.ComputerFactory;
import com.techforge.creational.factorymethod.PeripheralMaker;
import com.techforge.creational.singleton.AuditLog;

public class ComputerDirector {

    private final ComputerFactory factory;

    public ComputerDirector(ComputerFactory factory) {
        this.factory = factory;
    }

    public Computer assemble(String model, PeripheralMaker... makers) {
        ComputerBuilder builder = new ComputerBuilder()
                .model(model)
                .cpu(factory.createCpu())
                .gpu(factory.createGpu())
                .ram(factory.createRam());
        for (PeripheralMaker maker : makers) {
            builder.addPeripheral(maker.produce());
        }
        Computer computer = builder.build();
        AuditLog.getInstance().record("Собран компьютер " + model + " (" + factory.line() + ")");
        return computer;
    }
}
