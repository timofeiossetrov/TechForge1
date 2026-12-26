package com.techforge.behavioral.observer;

import com.techforge.order.Order;

public interface OrderObserver {

    void onStatusChanged(Order order);
}
