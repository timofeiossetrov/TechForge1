package com.techforge.app;

import com.techforge.creational.builder.Computer;
import com.techforge.creational.singleton.AuditLog;

public class Main {

    public static void main(String[] args) {
        Computer gaming = new CreationalDemo().run();
        new StructuralDemo().run(gaming);
        new BehavioralDemo().run(gaming);

        System.out.println();
        System.out.println("=== Журнал событий (Singleton AuditLog) ===");
        AuditLog.getInstance().entries().forEach(System.out::println);
    }
}
