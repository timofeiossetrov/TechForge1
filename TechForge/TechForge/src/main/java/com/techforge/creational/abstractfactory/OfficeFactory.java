package com.techforge.creational.abstractfactory;

public class OfficeFactory implements ComputerFactory {

    @Override
    public String line() {
        return "Офисная линейка";
    }

    @Override
    public Cpu createCpu() {
        return new OfficeCpu();
    }

    @Override
    public Gpu createGpu() {
        return new OfficeGpu();
    }

    @Override
    public Ram createRam() {
        return new OfficeRam();
    }
}
