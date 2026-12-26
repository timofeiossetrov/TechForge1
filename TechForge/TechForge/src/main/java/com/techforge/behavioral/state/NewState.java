package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class NewState implements OrderState {

    @Override
    public String title() {
        return "новый";
    }

    @Override
    public boolean allowsDiscountChange() {
        return true;
    }

    @Override
    public void pay(Order order) {
        order.changeState(new PaidState());
    }

    @Override
    public void cancel(Order order) {
        order.changeState(new CancelledState());
    }
}
