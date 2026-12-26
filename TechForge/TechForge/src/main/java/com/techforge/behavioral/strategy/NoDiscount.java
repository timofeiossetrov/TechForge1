package com.techforge.behavioral.strategy;

public class NoDiscount implements DiscountStrategy {

    @Override
    public String title() {
        return "без скидки";
    }

    @Override
    public int apply(int price) {
        return price;
    }
}
