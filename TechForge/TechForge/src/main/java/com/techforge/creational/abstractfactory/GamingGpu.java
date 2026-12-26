package com.techforge.creational.abstractfactory;

public class GamingGpu implements Gpu {

    private final String name;
    private final int price;
    private final int memoryGb;

    public GamingGpu() {
        this("NVIDIA GeForce RTX 4080", 105000, 16);
    }

    protected GamingGpu(String name, int price, int memoryGb) {
        this.name = name;
        this.price = price;
        this.memoryGb = memoryGb;
    }

    protected GamingGpu(GamingGpu source) {
        this(source.name, source.price, source.memoryGb);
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
    public int memoryGb() {
        return memoryGb;
    }

    @Override
    public Gpu copy() {
        return new GamingGpu(this);
    }
}
