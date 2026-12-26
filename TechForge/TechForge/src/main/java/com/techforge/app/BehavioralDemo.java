package com.techforge.app;

import com.techforge.behavioral.command.AssembleCommand;
import com.techforge.behavioral.command.CancelCommand;
import com.techforge.behavioral.command.DeliverCommand;
import com.techforge.behavioral.command.OrderProcessor;
import com.techforge.behavioral.command.PayCommand;
import com.techforge.behavioral.command.ShipCommand;
import com.techforge.behavioral.observer.AuditObserver;
import com.techforge.behavioral.observer.CustomerNotifier;
import com.techforge.behavioral.strategy.LargeOrderDiscount;
import com.techforge.behavioral.strategy.RegularCustomerDiscount;
import com.techforge.behavioral.template.GamingAssembly;
import com.techforge.behavioral.template.OfficeAssembly;
import com.techforge.creational.abstractfactory.OfficeFactory;
import com.techforge.creational.builder.Computer;
import com.techforge.creational.builder.ComputerDirector;
import com.techforge.creational.factorymethod.KeyboardMaker;
import com.techforge.creational.singleton.StoreConfig;
import com.techforge.order.Order;

public class BehavioralDemo {

    public void run(Computer gaming) {
        Computer gamingCopy = gaming.copy();
        gamingCopy.setOwner("Иван");
        Computer office = new ComputerDirector(new OfficeFactory())
                .assemble("Office Standard", new KeyboardMaker());
        office.setOwner("Мария");

        CustomerNotifier notifier = new CustomerNotifier();
        AuditObserver audit = new AuditObserver();
        Order first = new Order(1, gamingCopy);
        Order second = new Order(2, office);
        for (Order order : new Order[]{first, second}) {
            order.subscribe(notifier);
            order.subscribe(audit);
        }

        header("13. Strategy: выбор скидки");
        first.setDiscount(new LargeOrderDiscount());
        second.setDiscount(new RegularCustomerDiscount());
        printPrice(first);
        printPrice(second);

        header("14. Command, State и Observer: обработка заказа");
        OrderProcessor processor = new OrderProcessor();
        processor.execute(new PayCommand(first));
        AssembleCommand gamingAssembly = new AssembleCommand(first, new GamingAssembly());
        processor.execute(gamingAssembly);

        header("15. Template Method: этапы сборки");
        System.out.println("Игровая сборка:");
        gamingAssembly.report().forEach(step -> System.out.println("  - " + step));
        processor.execute(new PayCommand(second));
        AssembleCommand officeAssembly = new AssembleCommand(second, new OfficeAssembly());
        processor.execute(officeAssembly);
        System.out.println("Офисная сборка:");
        officeAssembly.report().forEach(step -> System.out.println("  - " + step));

        header("16. State: недопустимые действия и отмена");
        try {
            processor.execute(new DeliverCommand(first));
        } catch (IllegalStateException e) {
            System.out.println("Отклонено: " + e.getMessage());
        }
        System.out.println("Отмена последней команды (сборка заказа №2):");
        processor.undoLast();
        processor.execute(new CancelCommand(second));
        processor.execute(new ShipCommand(first));
        processor.execute(new DeliverCommand(first));
        System.out.println("Заказ №1: " + first.status() + ", заказ №2: " + second.status());
    }

    private void printPrice(Order order) {
        System.out.printf("Заказ №%d (%s): %,d -> %,d %s%n",
                order.number(), order.discount().title(), order.computer().totalPrice(),
                order.total(), StoreConfig.getInstance().currency());
    }

    private void header(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
