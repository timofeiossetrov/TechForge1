package com.techforge.creational.singleton;

import java.util.ArrayList;
import java.util.List;

public final class AuditLog {

    private static final AuditLog INSTANCE = new AuditLog();

    private final List<String> entries = new ArrayList<>();

    private AuditLog() {
    }

    public static AuditLog getInstance() {
        return INSTANCE;
    }

    public synchronized void record(String message) {
        entries.add(String.format("[%02d] %s", entries.size() + 1, message));
    }

    public synchronized List<String> entries() {
        return List.copyOf(entries);
    }
}
