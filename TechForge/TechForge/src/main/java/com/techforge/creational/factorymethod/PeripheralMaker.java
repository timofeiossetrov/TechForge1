package com.techforge.creational.factorymethod;

import com.techforge.creational.singleton.AuditLog;

public abstract class PeripheralMaker {

    protected abstract Peripheral create();

    public final Peripheral produce() {
        Peripheral peripheral = create();
        AuditLog.getInstance().record("Изготовлена периферия: " + peripheral.name());
        return peripheral;
    }
}
