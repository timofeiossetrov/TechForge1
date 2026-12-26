package com.techforge.creational.factorymethod;

public class Keyboard implements Peripheral {

    private final String name;
    private final int price;

    public Keyboard() {
        this("Клавиатура Keychron K8", 9500);
    }

    protected Keyboard(String name, int price) {
        this.name = name;
        this.price = price;
    }

    protected Keyboard(Keyboard source) {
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
        return new Keyboard(this);
    }
}
