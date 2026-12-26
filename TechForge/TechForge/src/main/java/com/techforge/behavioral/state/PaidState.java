package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class PaidState implements OrderState {

    @Override
    public String title() {
        return "оплачен";
    }

    @Override
    public void assemble(Order order) {
        order.changeState(new AssembledState());
    }

    @Override
    public void cancel(Order order) {
        order.changeState(new CancelledState());
    }
}
