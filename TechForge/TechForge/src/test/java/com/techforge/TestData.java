package com.techforge;

import com.techforge.creational.abstractfactory.GamingFactory;
import com.techforge.creational.builder.Computer;
import com.techforge.creational.builder.ComputerBuilder;

public final class TestData {

    private TestData() {
    }

    public static Computer gamingComputer() {
        GamingFactory factory = new GamingFactory();
        return new ComputerBuilder()
                .model("Test PC")
                .cpu(factory.createCpu())
                .gpu(factory.createGpu())
                .ram(factory.createRam())
                .owner("Иван")
                .build();
    }
}
