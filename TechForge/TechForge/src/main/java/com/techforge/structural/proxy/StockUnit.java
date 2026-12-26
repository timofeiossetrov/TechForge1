package com.techforge.structural.proxy;

import com.techforge.structural.flyweight.ProductModel;

public class StockUnit {

    private final ProductModel model;
    private final String serialNumber;

    public StockUnit(ProductModel model, String serialNumber) {
        this.model = model;
        this.serialNumber = serialNumber;
    }

    public ProductModel model() {
        return model;
    }

    public String serialNumber() {
        return serialNumber;
    }

    public String describe() {
        return model.describe(serialNumber);
    }
}
