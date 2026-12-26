package com.techforge.creational.builder;

import com.techforge.creational.abstractfactory.Cpu;
import com.techforge.creational.abstractfactory.Gpu;
import com.techforge.creational.abstractfactory.Ram;
import com.techforge.creational.factorymethod.Peripheral;

import java.util.ArrayList;
import java.util.List;

public class ComputerBuilder {

    private String model = "Безымянная сборка";
    private Cpu cpu;
    private Gpu gpu;
    private Ram ram;
    private final List<Peripheral> peripherals = new ArrayList<>();
    private String owner;

    public ComputerBuilder model(String model) {
        this.model = model;
        return this;
    }

    public ComputerBuilder cpu(Cpu cpu) {
        this.cpu = cpu;
        return this;
    }

    public ComputerBuilder gpu(Gpu gpu) {
        this.gpu = gpu;
        return this;
    }

    public ComputerBuilder ram(Ram ram) {
        this.ram = ram;
        return this;
    }

    public ComputerBuilder addPeripheral(Peripheral peripheral) {
        this.peripherals.add(peripheral);
        return this;
    }

    public ComputerBuilder owner(String owner) {
        this.owner = owner;
        return this;
    }

    public Computer build() {
        if (cpu == null || gpu == null || ram == null) {
            throw new IllegalStateException("Для сборки нужны процессор, видеокарта и память");
        }
        return new Computer(this);
    }

    String model() {
        return model;
    }

    Cpu cpu() {
        return cpu;
    }

    Gpu gpu() {
        return gpu;
    }

    Ram ram() {
        return ram;
    }

    List<Peripheral> peripherals() {
        return peripherals;
    }

    String owner() {
        return owner;
    }
}
