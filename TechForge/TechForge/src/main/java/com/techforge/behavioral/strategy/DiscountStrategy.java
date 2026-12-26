package com.techforge.behavioral.strategy;

public interface DiscountStrategy {

    String title();

    int apply(int price);
}
