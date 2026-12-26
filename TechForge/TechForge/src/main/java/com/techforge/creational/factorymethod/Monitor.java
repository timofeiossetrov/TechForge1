package com.techforge.creational.factorymethod;

public class Monitor implements Peripheral {

    private final String name;
    private final int price;

    public Monitor() {
        this("Монитор LG UltraGear 27\"", 24900);
    }

    protected Monitor(String name, int price) {
        this.name = name;
        this.price = price;
    }

    protected Monitor(Monitor source) {
        this(source.name, source.price);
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
    public Peripheral copy() {
        return new Monitor(this);
    }
}
