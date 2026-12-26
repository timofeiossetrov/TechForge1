package com.techforge.structural.composite;

import java.util.List;

public interface CatalogItem {

    String name();

    int price();

    List<String> describe(String indent);
}
