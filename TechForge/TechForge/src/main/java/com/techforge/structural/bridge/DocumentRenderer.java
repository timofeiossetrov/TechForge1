package com.techforge.structural.bridge;

public interface DocumentRenderer {

    String header(String title);

    String line(String text);

    String footer();
}
