package com.techforge.creational.prototype;

import com.techforge.creational.builder.Computer;
import com.techforge.creational.singleton.AuditLog;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class ComputerCatalog {

    private final Map<String, Computer> templates = new LinkedHashMap<>();

    public void register(String key, Computer template) {
        templates.put(key, template.copy());
        AuditLog.getInstance().record("В каталог добавлен шаблон: " + key);
    }

    public Computer create(String key, String owner) {
        Computer template = templates.get(key);
        if (template == null) {
            throw new IllegalArgumentException("Нет шаблона: " + key);
        }
        Computer clone = template.copy();
        clone.setOwner(owner);
        AuditLog.getInstance().record("Клонирован шаблон " + key + " для " + owner);
        return clone;
    }

    public Set<String> keys() {
        return Set.copyOf(templates.keySet());
    }
}
