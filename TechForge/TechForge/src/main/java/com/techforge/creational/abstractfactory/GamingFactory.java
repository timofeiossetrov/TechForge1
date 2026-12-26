package com.techforge.creational.abstractfactory;

public class GamingFactory implements ComputerFactory {

    @Override
    public String line() {
        return "Игровая линейка";
    }

    @Override
    public Cpu createCpu() {
        return new GamingCpu();
    }

    @Override
    public Gpu createGpu() {
        return new GamingGpu();
    }

    @Override
    public Ram createRam() {
        return new GamingRam();
    }
}
