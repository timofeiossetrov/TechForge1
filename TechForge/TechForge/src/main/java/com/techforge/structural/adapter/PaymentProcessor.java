package com.techforge.structural.adapter;

public interface PaymentProcessor {

    boolean pay(String customer, int amount);
}
