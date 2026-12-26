package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class CancelledState implements OrderState {

    @Override
    public String title() {
        return "отменён";
    }
}
