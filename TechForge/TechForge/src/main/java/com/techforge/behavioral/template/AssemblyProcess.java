package com.techforge.behavioral.template;

import com.techforge.creational.builder.Computer;
import java.util.ArrayList;
import java.util.List;

public abstract class AssemblyProcess {

    public final List<String> run(Computer computer) {
        List<String> steps = new ArrayList<>();
        steps.add(checkComponents(computer));
        steps.add("Установка комплектующих в корпус");
        steps.add(installSoftware());
        if (needsStressTest()) {
            steps.add("Стресс-тест под нагрузкой");
        }
        steps.add("Упаковка: " + computer.model());
        return steps;
    }

    private String checkComponents(Computer computer) {
        return "Проверка комплектующих: " + computer.cpu().name() + ", "
                + computer.gpu().name() + ", " + computer.ram().name();
    }

    protected abstract String installSoftware();

    protected boolean needsStressTest() {
        return false;
    }
}
