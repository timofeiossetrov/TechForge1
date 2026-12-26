package com.techforge.behavioral.command;

import com.techforge.order.Order;

public class ShipCommand extends StateChangingCommand {

    public ShipCommand(Order order) {
        super(order);
    }

    @Override
    public String name() {
        return "Отправка заказа №" + order.number();
    }

    @Override
    protected void perform() {
        order.ship();
    }
}
