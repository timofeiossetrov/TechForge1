package com.techforge.creational;

import com.techforge.TestData;
import com.techforge.creational.abstractfactory.GamingFactory;
import com.techforge.creational.abstractfactory.OfficeFactory;
import com.techforge.creational.builder.Computer;
import com.techforge.creational.builder.ComputerBuilder;
import com.techforge.creational.factorymethod.Keyboard;
import com.techforge.creational.factorymethod.KeyboardMaker;
import com.techforge.creational.prototype.ComputerCatalog;
import com.techforge.creational.singleton.AuditLog;
import com.techforge.creational.singleton.StoreConfig;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreationalPatternsTest {

    @Test
    void singletonReturnsSameInstance() {
        assertSame(StoreConfig.getInstance(), StoreConfig.getInstance());
        assertSame(AuditLog.getInstance(), AuditLog.getInstance());
    }

    @Test
    void factoryMethodCreatesKeyboard() {
        assertInstanceOf(Keyboard.class, new KeyboardMaker().produce());
    }

    @Test
    void abstractFactoriesCreateDifferentFamilies() {
        assertEquals(16, new GamingFactory().createCpu().cores());
        assertEquals(10, new OfficeFactory().createCpu().cores());
    }

    @Test
    void builderRejectsIncompleteComputer() {
        assertThrows(IllegalStateException.class, () -> new ComputerBuilder().build());
    }

    @Test
    void prototypeMakesDeepCopy() {
        ComputerCatalog catalog = new ComputerCatalog();
        catalog.register("gaming", TestData.gamingComputer());

        Computer first = catalog.create("gaming", "Иван");
        Computer second = catalog.create("gaming", "Мария");

        assertNotSame(first.cpu(), second.cpu());
        assertNotSame(first.gpu(), second.gpu());
        assertNotSame(first.ram(), second.ram());
        assertEquals(first.totalPrice(), second.totalPrice());
    }
}
