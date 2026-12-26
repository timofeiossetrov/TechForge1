package com.techforge.creational.builder;

import com.techforge.creational.abstractfactory.Cpu;
import com.techforge.creational.abstractfactory.Gpu;
import com.techforge.creational.abstractfactory.Ram;
import com.techforge.creational.factorymethod.Peripheral;
import com.techforge.creational.prototype.Prototype;
import com.techforge.creational.singleton.StoreConfig;

import java.util.ArrayList;
import java.util.List;

public class Computer implements Prototype<Computer> {

    private final String model;
    private final Cpu cpu;
    private final Gpu gpu;
    private final Ram ram;
    private final List<Peripheral> peripherals;
    private String owner;

    Computer(ComputerBuilder builder) {
        this.model = builder.model();
        this.cpu = builder.cpu();
        this.gpu = builder.gpu();
        this.ram = builder.ram();
        this.peripherals = new ArrayList<>(builder.peripherals());
        this.owner = builder.owner();
    }

    private Computer(Computer source) {
        this.model = source.model;
        this.cpu = source.cpu.copy();
        this.gpu = source.gpu.copy();
        this.ram = source.ram.copy();
        this.peripherals = new ArrayList<>();
        for (Peripheral peripheral : source.peripherals) {
            this.peripherals.add(peripheral.copy());
        }
        this.owner = source.owner;
    }

    @Override
    public Computer copy() {
        return new Computer(this);
    }

    public String model() {
        return model;
    }

    public Cpu cpu() {
        return cpu;
    }

    public Gpu gpu() {
        return gpu;
    }

    public Ram ram() {
        return ram;
    }

    public String owner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<Peripheral> peripherals() {
        return List.copyOf(peripherals);
    }

    public void addPeripheral(Peripheral peripheral) {
        peripherals.add(peripheral);
    }

    public int totalPrice() {
        int sum = cpu.price() + gpu.price() + ram.price();
        for (Peripheral peripheral : peripherals) {
            sum += peripheral.price();
        }
        return sum;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s | владелец: %s%n", model, owner == null ? "не назначен" : owner));
        sb.append(String.format("  CPU : %s, %d ядер%n", cpu.name(), cpu.cores()));
        sb.append(String.format("  GPU : %s, %d ГБ%n", gpu.name(), gpu.memoryGb()));
        sb.append(String.format("  RAM : %s, %d ГБ%n", ram.name(), ram.sizeGb()));
        for (Peripheral peripheral : peripherals) {
            sb.append(String.format("  +   : %s%n", peripheral.name()));
        }
        sb.append(String.format("  Итого: %,d %s", totalPrice(), StoreConfig.getInstance().currency()));
        return sb.toString();
    }
}
