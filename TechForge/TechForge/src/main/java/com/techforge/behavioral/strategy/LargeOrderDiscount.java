package com.techforge.behavioral.strategy;

public class LargeOrderDiscount implements DiscountStrategy {

    private static final int THRESHOLD = 150_000;

    @Override
    public String title() {
        return "крупный заказ, 10% от 150 000";
    }

    @Override
    public int apply(int price) {
        return price >= THRESHOLD ? price - price * 10 / 100 : price;
    }
}
