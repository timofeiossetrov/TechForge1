package com.techforge.behavioral.state;

import com.techforge.order.Order;

public class DeliveredState implements OrderState {

    @Override
    public String title() {
        return "вручён";
    }
}
