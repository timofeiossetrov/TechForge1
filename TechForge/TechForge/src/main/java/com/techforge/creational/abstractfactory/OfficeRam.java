package com.techforge.creational.abstractfactory;

public class OfficeRam implements Ram {

    private final String name;
    private final int price;
    private final int sizeGb;

    public OfficeRam() {
        this("Crucial DDR4-3200", 5000, 16);
    }

    protected OfficeRam(String name, int price, int sizeGb) {
        this.name = name;
        this.price = price;
        this.sizeGb = sizeGb;
    }

    protected OfficeRam(OfficeRam source) {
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
        return new OfficeRam(this);
    }
}
