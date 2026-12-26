package com.techforge.behavioral.state;

import com.techforge.order.Order;

public interface OrderState {

    String title();

    default boolean allowsDiscountChange() {
        return false;
    }

    default void pay(Order order) {
        throw new IllegalStateException("Нельзя оплатить заказ в статусе: " + title());
    }

    default void assemble(Order order) {
        throw new IllegalStateException("Нельзя собрать заказ в статусе: " + title());
    }

    default void ship(Order order) {
        throw new IllegalStateException("Нельзя отправить заказ в статусе: " + title());
    }

    default void deliver(Order order) {
        throw new IllegalStateException("Нельзя вручить заказ в статусе: " + title());
    }

    default void cancel(Order order) {
        throw new IllegalStateException("Нельзя отменить заказ в статусе: " + title());
    }
}
