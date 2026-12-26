package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class ShippedState implements OrderState {

    @Override
    public String title() {
        return "отправлен";
    }

    @Override
    public void deliver(Order order) {
        order.changeState(new DeliveredState());
    }
}
