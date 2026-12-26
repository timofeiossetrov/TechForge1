package com.techforge.order;

import com.techforge.behavioral.observer.OrderObserver;
import com.techforge.behavioral.state.NewState;
import com.techforge.behavioral.state.OrderState;
import com.techforge.behavioral.strategy.DiscountStrategy;
import com.techforge.behavioral.strategy.NoDiscount;
import com.techforge.creational.builder.Computer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {

    private final int number;
    private final Computer computer;
    private final List<OrderObserver> observers = new ArrayList<>();
    private OrderState state = new NewState();
    private DiscountStrategy discount = new NoDiscount();

    private int servicesPrice;

    public Order(int number, Computer computer) {
        this.number = number;
        this.computer = Objects.requireNonNull(computer);
        Objects.requireNonNull(computer.owner(), "У заказа должен быть владелец");
    }

    public void subscribe(OrderObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(OrderObserver observer) {
        observers.remove(observer);
    }

    public void pay() {
        state.pay(this);
    }

    public void assemble() {
        state.assemble(this);
    }

    public void ship() {
        state.ship(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public void changeState(OrderState newState) {
        this.state = newState;
        for (OrderObserver observer : List.copyOf(observers)) {
            observer.onStatusChanged(this);
        }
    }

    public void setDiscount(DiscountStrategy discount) {
        if (!state.allowsDiscountChange()) {
            throw new IllegalStateException("Скидку можно менять только до оплаты");
        }
        this.discount = Objects.requireNonNull(discount);
    }

    public void setServicesPrice(int servicesPrice) {
        if (!(state instanceof NewState)) {
            throw new IllegalStateException("Услуги можно менять только до оплаты");
        }
        this.servicesPrice = servicesPrice;
    }

    public int total() {
        return discount.apply(computer.totalPrice()) + servicesPrice;
    }

    public int number() {
        return number;
    }

    public Computer computer() {
        return computer;
    }

    public String customer() {
        return computer.owner();
    }

    public OrderState state() {
        return state;
    }

    public String status() {
        return state.title();
    }

    public DiscountStrategy discount() {
        return discount;
    }
}
