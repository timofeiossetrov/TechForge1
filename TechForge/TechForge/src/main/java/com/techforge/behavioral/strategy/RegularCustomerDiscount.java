package com.techforge.behavioral.strategy;

public class RegularCustomerDiscount implements DiscountStrategy {

    @Override
    public String title() {
        return "постоянный клиент, 5%";
    }

    @Override
    public int apply(int price) {
        return price - price * 5 / 100;
    }
}
