package com.techforge.structural.facade;

import com.techforge.behavioral.command.AssembleCommand;
import com.techforge.behavioral.command.OrderProcessor;
import com.techforge.behavioral.command.PayCommand;
import com.techforge.behavioral.command.ShipCommand;
import com.techforge.behavioral.state.NewState;
import com.techforge.behavioral.template.AssemblyProcess;
import com.techforge.order.Order;
import com.techforge.structural.adapter.PaymentProcessor;
import com.techforge.structural.bridge.DocumentRenderer;
import com.techforge.structural.bridge.Receipt;
import com.techforge.structural.bridge.WarrantyCard;
import com.techforge.structural.composite.CatalogItem;
import com.techforge.structural.composite.ComputerBundleFactory;
import com.techforge.structural.proxy.StockUnit;
import com.techforge.structural.proxy.Warehouse;
import java.util.List;
import java.util.function.UnaryOperator;

public class StoreFacade {

    private final PaymentProcessor payment;
    private final Warehouse warehouse;
    private final DocumentRenderer renderer;
    private final ComputerBundleFactory bundles = new ComputerBundleFactory();
    private final OrderProcessor processor = new OrderProcessor();

    public StoreFacade(PaymentProcessor payment, Warehouse warehouse, DocumentRenderer renderer) {
        this.payment = payment;
        this.warehouse = warehouse;
        this.renderer = renderer;
    }

    public PurchaseResult purchase(Order order, AssemblyProcess assembly, UnaryOperator<CatalogItem> services) {
        if (!(order.state() instanceof NewState)) {
            throw new IllegalStateException("Купить можно только новый заказ");
        }
        CatalogItem bundle = bundles.create(order.computer());
        CatalogItem withServices = services.apply(bundle);
        order.setServicesPrice(withServices.price() - bundle.price());

        if (!payment.pay(order.customer(), order.total())) {
            throw new IllegalStateException("Банк отклонил платёж");
        }
        processor.execute(new PayCommand(order));
        List<StockUnit> units = warehouse.reserve(order);
        AssembleCommand assemble = new AssembleCommand(order, assembly);
        processor.execute(assemble);
        processor.execute(new ShipCommand(order));

        return new PurchaseResult(
                new Receipt(renderer, order, withServices).print(),
                new WarrantyCard(renderer, order, units).print(),
                assemble.report());
    }
}
