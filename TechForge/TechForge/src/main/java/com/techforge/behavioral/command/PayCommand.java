package com.techforge.behavioral.command;

import com.techforge.order.Order;

public class PayCommand extends StateChangingCommand {

    public PayCommand(Order order) {
        super(order);
    }

    @Override
    public String name() {
        return "Оплата заказа №" + order.number();
    }

    @Override
    protected void perform() {
        order.pay();
    }
}
