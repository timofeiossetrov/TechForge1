package com.techforge.behavioral.command;

import com.techforge.order.Order;

public class DeliverCommand extends StateChangingCommand {

    public DeliverCommand(Order order) {
        super(order);
    }

    @Override
    public String name() {
        return "Вручение заказа №" + order.number();
    }

    @Override
    protected void perform() {
        order.deliver();
    }
}
