package com.techforge.creational.factorymethod;

public class Mouse implements Peripheral {

    private final String name;
    private final int price;

    public Mouse() {
        this("Мышь Logitech G Pro", 8900);
    }

    protected Mouse(String name, int price) {
        this.name = name;
        this.price = price;
    }

    protected Mouse(Mouse source) {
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
        return new Mouse(this);
    }
}
