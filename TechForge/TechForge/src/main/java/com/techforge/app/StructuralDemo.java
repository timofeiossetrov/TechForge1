package com.techforge.app;

import com.techforge.behavioral.observer.CustomerNotifier;
import com.techforge.behavioral.strategy.RegularCustomerDiscount;
import com.techforge.behavioral.template.GamingAssembly;
import com.techforge.creational.builder.Computer;
import com.techforge.order.Order;
import com.techforge.structural.adapter.BankTerminalAdapter;
import com.techforge.structural.adapter.LegacyBankTerminal;
import com.techforge.structural.adapter.PaymentProcessor;
import com.techforge.structural.bridge.HtmlRenderer;
import com.techforge.structural.bridge.PlainTextRenderer;
import com.techforge.structural.bridge.Receipt;
import com.techforge.structural.composite.CatalogItem;
import com.techforge.structural.composite.ComputerBundleFactory;
import com.techforge.structural.decorator.ExtendedWarranty;
import com.techforge.structural.decorator.HomeDelivery;
import com.techforge.structural.facade.PurchaseResult;
import com.techforge.structural.facade.StoreFacade;
import com.techforge.structural.flyweight.ProductModelFactory;
import com.techforge.structural.proxy.WarehouseProxy;

public class StructuralDemo {

    public void run(Computer gaming) {
        Computer computer = gaming.copy();
        computer.setOwner("Пётр");

        header("6. Composite: состав компьютера");
        CatalogItem bundle = new ComputerBundleFactory().create(computer);
        bundle.describe("").forEach(System.out::println);

        header("7. Decorator: дополнительные услуги");
        CatalogItem withServices = new HomeDelivery(new ExtendedWarranty(bundle));
        System.out.println(withServices.name());
        System.out.printf("Было %,d, стало %,d%n", bundle.price(), withServices.price());

        header("8. Adapter: оплата через старый банковский терминал");
        PaymentProcessor payment = new BankTerminalAdapter(new LegacyBankTerminal());
        System.out.println("Платёж на 1 000 принят: " + payment.pay("Пётр", 1_000));
        System.out.println("Платёж на 900 000 принят: " + payment.pay("Пётр", 900_000));

        header("9. Proxy: доступ к складу");
        ProductModelFactory models = new ProductModelFactory();
        WarehouseProxy warehouse = new WarehouseProxy(models);
        Order order = new Order(3, computer);
        try {
            warehouse.reserve(order);
        } catch (IllegalStateException e) {
            System.out.println("Отклонено: " + e.getMessage());
        }
        System.out.println("Настоящий склад загружен: " + warehouse.isLoaded());

        header("10. Facade: покупка одним вызовом");
        order.subscribe(new CustomerNotifier());
        order.setDiscount(new RegularCustomerDiscount());
        StoreFacade store = new StoreFacade(payment, warehouse, new PlainTextRenderer());
        PurchaseResult result = store.purchase(order, new GamingAssembly(),
                item -> new HomeDelivery(new ExtendedWarranty(item)));
        System.out.println("Настоящий склад загружен: " + warehouse.isLoaded());
        result.assemblyReport().forEach(step -> System.out.println("  - " + step));

        header("11. Bridge: разные документы и форматы");
        System.out.print(result.receipt());
        System.out.print(result.warrantyCard());
        System.out.println("Тот же чек в HTML:");
        System.out.print(new Receipt(new HtmlRenderer(), order, withServices).print());

        header("12. Flyweight: общие модели товаров");
        int before = models.size();
        Order repeat = new Order(4, computer.copy());
        store.purchase(repeat, new GamingAssembly(), item -> item);
        System.out.println("Моделей после первого заказа: " + before);
        System.out.println("Моделей после второго такого же: " + models.size());
    }

    private void header(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
