package com.techforge.structural.adapter;

public class BankTerminalAdapter implements PaymentProcessor {

    private final LegacyBankTerminal terminal;

    public BankTerminalAdapter(LegacyBankTerminal terminal) {
        this.terminal = terminal;
    }

    @Override
    public boolean pay(String customer, int amount) {
        long kopecks = amount * 100L;
        return terminal.makeTransaction(kopecks, customer) == LegacyBankTerminal.APPROVED;
    }
}
