package com.techforge.behavioral.command;

import com.techforge.order.Order;

public class CancelCommand extends StateChangingCommand {

    public CancelCommand(Order order) {
        super(order);
    }

    @Override
    public String name() {
        return "Отмена заказа №" + order.number();
    }

    @Override
    protected void perform() {
        order.cancel();
    }
}
