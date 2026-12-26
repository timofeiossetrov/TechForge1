package com.techforge.creational.abstractfactory;

public class OfficeCpu implements Cpu {

    private final String name;
    private final int price;
    private final int cores;

    public OfficeCpu() {
        this("Intel Core i5-13400", 21000, 10);
    }

    protected OfficeCpu(String name, int price, int cores) {
        this.name = name;
        this.price = price;
        this.cores = cores;
    }

    protected OfficeCpu(OfficeCpu source) {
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
        return new OfficeCpu(this);
    }
}
