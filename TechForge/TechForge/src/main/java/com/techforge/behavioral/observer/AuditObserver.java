package com.techforge.behavioral.observer;

import com.techforge.creational.singleton.AuditLog;
import com.techforge.order.Order;

public class AuditObserver implements OrderObserver {

    @Override
    public void onStatusChanged(Order order) {
        AuditLog.getInstance().record("Заказ №" + order.number() + " -> " + order.status());
    }
}
