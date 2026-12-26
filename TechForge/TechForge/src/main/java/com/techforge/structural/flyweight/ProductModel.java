package com.techforge.structural.flyweight;

public interface ProductModel {

    String name();

    int warrantyMonths();

    String describe(String serialNumber);
}
