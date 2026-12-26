package com.techforge.app;

import com.techforge.creational.abstractfactory.ComputerFactory;
import com.techforge.creational.abstractfactory.GamingFactory;
import com.techforge.creational.abstractfactory.OfficeFactory;
import com.techforge.creational.builder.Computer;
import com.techforge.creational.builder.ComputerBuilder;
import com.techforge.creational.builder.ComputerDirector;
import com.techforge.creational.factorymethod.KeyboardMaker;
import com.techforge.creational.factorymethod.MonitorMaker;
import com.techforge.creational.factorymethod.MouseMaker;
import com.techforge.creational.factorymethod.Peripheral;
import com.techforge.creational.factorymethod.PeripheralMaker;
import com.techforge.creational.prototype.ComputerCatalog;
import com.techforge.creational.singleton.AuditLog;
import com.techforge.creational.singleton.StoreConfig;
import java.util.List;

public class CreationalDemo {

    public Computer run() {
        demonstrateSingleton();
        demonstrateFactoryMethod();
        demonstrateAbstractFactory();
        Computer gaming = demonstrateBuilder();
        demonstratePrototype(gaming);
        return gaming;
    }

    private static void demonstrateSingleton() {
        header("1. Singleton: конфигурация магазина и журнал");
        StoreConfig first = StoreConfig.getInstance();
        StoreConfig second = StoreConfig.getInstance();
        System.out.println("Магазин: " + first.storeName());
        System.out.println("StoreConfig: один и тот же объект? " + (first == second));
        System.out.println("AuditLog: один и тот же объект? "
                + (AuditLog.getInstance() == AuditLog.getInstance()));
    }

    private static void demonstrateFactoryMethod() {
        header("2. Factory Method: производство периферии");
        List<PeripheralMaker> makers = List.of(new KeyboardMaker(), new MouseMaker(), new MonitorMaker());
        String currency = StoreConfig.getInstance().currency();
        for (PeripheralMaker maker : makers) {
            Peripheral item = maker.produce();
            System.out.printf("%-32s %,8d %s%n", item.name(), item.price(), currency);
        }
    }

    private static void demonstrateAbstractFactory() {
        header("3. Abstract Factory: семейства комплектующих");
        List<ComputerFactory> factories = List.of(new GamingFactory(), new OfficeFactory());
        for (ComputerFactory factory : factories) {
            System.out.println(factory.line() + ":");
            System.out.printf("  %-28s %d ядер%n", factory.createCpu().name(), factory.createCpu().cores());
            System.out.printf("  %-28s %d ГБ%n", factory.createGpu().name(), factory.createGpu().memoryGb());
            System.out.printf("  %-28s %d ГБ%n", factory.createRam().name(), factory.createRam().sizeGb());
        }
    }

    private static Computer demonstrateBuilder() {
        header("4. Builder: пошаговая сборка компьютеров");

        Computer custom = new ComputerBuilder()
                .model("Custom Workstation")
                .cpu(new GamingFactory().createCpu())
                .gpu(new OfficeFactory().createGpu())
                .ram(new GamingFactory().createRam())
                .addPeripheral(new KeyboardMaker().produce())
                .owner("Заказ #1")
                .build();
        System.out.println(custom);
        System.out.println();

        ComputerDirector director = new ComputerDirector(new GamingFactory());
        Computer gaming = director.assemble(
                "Gaming Beast",
                new KeyboardMaker(), new MouseMaker(), new MonitorMaker());
        System.out.println(gaming);

        try {
            new ComputerBuilder().model("Неполная сборка").build();
        } catch (IllegalStateException e) {
            System.out.println();
            System.out.println("Некорректная сборка отклонена: " + e.getMessage());
        }
        return gaming;
    }

    private static void demonstratePrototype(Computer gaming) {
        header("5. Prototype: клонирование готовых конфигураций");
        ComputerCatalog catalog = new ComputerCatalog();
        catalog.register("gaming", gaming);
        catalog.register("office", new ComputerDirector(new OfficeFactory())
                .assemble("Office Standard", new KeyboardMaker(), new MouseMaker()));

        Computer ivan = catalog.create("gaming", "Иван");
        Computer maria = catalog.create("gaming", "Мария");
        maria.addPeripheral(new MonitorMaker().produce());

        System.out.println(ivan);
        System.out.println();
        System.out.println(maria);
        System.out.println();
        System.out.println("Клоны разные объекты: " + (ivan != maria));
        System.out.println("CPU разные объекты: " + (ivan.cpu() != maria.cpu()));
        System.out.println("GPU разные объекты: " + (ivan.gpu() != maria.gpu()));
        System.out.println("RAM разные объекты: " + (ivan.ram() != maria.ram()));
        System.out.println("Клавиатуры разные объекты: "
                + (ivan.peripherals().get(0) != maria.peripherals().get(0)));
        System.out.println("Периферии у Ивана: " + ivan.peripherals().size()
                + ", у Марии: " + maria.peripherals().size());
        System.out.println("Оригинал не изменился: " + (gaming.owner() == null));
    }

    private static void header(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
