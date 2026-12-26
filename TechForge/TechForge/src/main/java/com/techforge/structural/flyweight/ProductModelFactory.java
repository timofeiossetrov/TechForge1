package com.techforge.structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class ProductModelFactory {

    private final Map<String, ProductModel> models = new HashMap<>();

    public ProductModel get(String name, int warrantyMonths) {
        return models.computeIfAbsent(name + "|" + warrantyMonths,
                key -> new SharedProductModel(name, warrantyMonths));
    }

    public int size() {
        return models.size();
    }
}
