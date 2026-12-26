package com.techforge.structural.bridge;

public class PlainTextRenderer implements DocumentRenderer {

    @Override
    public String header(String title) {
        return "----- " + title + " -----\n";
    }

    @Override
    public String line(String text) {
        return text + "\n";
    }

    @Override
    public String footer() {
        return "-----\n";
    }
}
