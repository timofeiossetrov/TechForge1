package com.techforge.behavioral.observer;

import com.techforge.order.Order;
import java.util.ArrayList;
import java.util.List;

public class CustomerNotifier implements OrderObserver {

    private final List<String> messages = new ArrayList<>();

    @Override
    public void onStatusChanged(Order order) {
        String message = String.format("%s, ваш заказ №%d: %s",
                order.customer(), order.number(), order.status());
        messages.add(message);
        System.out.println("  [SMS] " + message);
    }

    public List<String> messages() {
        return List.copyOf(messages);
    }
}
