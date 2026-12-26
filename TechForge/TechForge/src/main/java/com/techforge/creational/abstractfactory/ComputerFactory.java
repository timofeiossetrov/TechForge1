package com.techforge.creational.abstractfactory;

public interface ComputerFactory {

    String line();

    Cpu createCpu();

    Gpu createGpu();

    Ram createRam();
}
