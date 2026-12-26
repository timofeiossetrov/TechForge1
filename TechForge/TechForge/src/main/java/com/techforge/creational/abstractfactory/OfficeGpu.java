package com.techforge.creational.abstractfactory;

public class OfficeGpu implements Gpu {

    private final String name;
    private final int price;
    private final int memoryGb;

    public OfficeGpu() {
        this("Intel Arc A380", 14000, 6);
    }

    protected OfficeGpu(String name, int price, int memoryGb) {
        this.name = name;
        this.price = price;
        this.memoryGb = memoryGb;
    }

    protected OfficeGpu(OfficeGpu source) {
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
        return new OfficeGpu(this);
    }
}
