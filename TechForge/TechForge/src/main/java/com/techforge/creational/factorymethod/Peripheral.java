package com.techforge.creational.factorymethod;

import com.techforge.creational.prototype.Prototype;

public interface Peripheral extends Prototype<Peripheral> {

    String name();

    int price();
}
