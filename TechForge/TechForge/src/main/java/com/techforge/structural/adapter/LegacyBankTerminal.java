package com.techforge.structural.adapter;

public class LegacyBankTerminal {

    public static final int APPROVED = 0;
    public static final int DECLINED = 1;

    private static final long LIMIT_IN_KOPECKS = 50_000_000L;

    public int makeTransaction(long kopecks, String clientCode) {
        return kopecks > 0 && kopecks <= LIMIT_IN_KOPECKS ? APPROVED : DECLINED;
    }
}
