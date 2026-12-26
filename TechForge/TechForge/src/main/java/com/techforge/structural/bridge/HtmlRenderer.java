package com.techforge.structural.bridge;

public class HtmlRenderer implements DocumentRenderer {

    @Override
    public String header(String title) {
        return "<html><body><h1>" + escape(title) + "</h1>\n";
    }

    @Override
    public String line(String text) {
        return "<p>" + escape(text) + "</p>\n";
    }

    @Override
    public String footer() {
        return "</body></html>\n";
    }

    private String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
