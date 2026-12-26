package com.techforge.structural.flyweight;

public class SharedProductModel implements ProductModel {

    private final String name;
    private final int warrantyMonths;

    SharedProductModel(String name, int warrantyMonths) {
        this.name = name;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int warrantyMonths() {
        return warrantyMonths;
    }

    @Override
    public String describe(String serialNumber) {
        return String.format("%s, серийный номер %s, гарантия %d мес.", name, serialNumber, warrantyMonths);
    }
}
