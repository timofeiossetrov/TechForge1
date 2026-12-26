package com.techforge.structural.bridge;

import java.util.List;

public abstract class OrderDocument {

    private final DocumentRenderer renderer;

    protected OrderDocument(DocumentRenderer renderer) {
        this.renderer = renderer;
    }

    protected abstract String title();

    protected abstract List<String> lines();

    public String print() {
        StringBuilder result = new StringBuilder(renderer.header(title()));
        lines().forEach(text -> result.append(renderer.line(text)));
        return result.append(renderer.footer()).toString();
    }
}
