package com.techforge.creational.abstractfactory;

public class GamingRam implements Ram {

    private final String name;
    private final int price;
    private final int sizeGb;

    public GamingRam() {
        this("Kingston Fury DDR5-6000", 12000, 32);
    }

    protected GamingRam(String name, int price, int sizeGb) {
        this.name = name;
        this.price = price;
        this.sizeGb = sizeGb;
    }

    protected GamingRam(GamingRam source) {
        this(source.name, source.price, source.sizeGb);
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
    public int sizeGb() {
        return sizeGb;
    }

    @Override
    public Ram copy() {
        return new GamingRam(this);
    }
}
