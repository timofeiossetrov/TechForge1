package com.techforge.creational.abstractfactory;

public class GamingCpu implements Cpu {

    private final String name;
    private final int price;
    private final int cores;

    public GamingCpu() {
        this("AMD Ryzen 9 7950X", 52000, 16);
    }

    protected GamingCpu(String name, int price, int cores) {
        this.name = name;
        this.price = price;
        this.cores = cores;
    }

    protected GamingCpu(GamingCpu source) {
        this(source.name, source.price, source.cores);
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
    public int cores() {
        return cores;
    }

    @Override
    public Cpu copy() {
        return new GamingCpu(this);
    }
}
