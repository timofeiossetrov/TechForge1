package com.techforge.creational.singleton;

public final class StoreConfig {

    private static volatile StoreConfig instance;

    private final String storeName;
    private final String currency;

    private StoreConfig() {
        this.storeName = "TechForge";
        this.currency = "руб.";
    }

    public static StoreConfig getInstance() {
        StoreConfig local = instance;
        if (local == null) {
            synchronized (StoreConfig.class) {
                local = instance;
                if (local == null) {
                    local = new StoreConfig();
                    instance = local;
                }
            }
        }
        return local;
    }

    public String storeName() {
        return storeName;
    }

    public String currency() {
        return currency;
    }
}
