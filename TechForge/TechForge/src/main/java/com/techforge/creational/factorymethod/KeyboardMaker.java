package com.techforge.creational.factorymethod;

public class KeyboardMaker extends PeripheralMaker {

    @Override
    protected Peripheral create() {
        return new Keyboard();
    }
}
