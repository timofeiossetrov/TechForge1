package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class AssembledState implements OrderState {

    @Override
    public String title() {
        return "собран";
    }

    @Override
    public void ship(Order order) {
        order.changeState(new ShippedState());
    }

    @Override
    public void cancel(Order order) {
        order.changeState(new CancelledState());
    }
}
