package com.techforge.structural.decorator;

import com.techforge.structural.composite.CatalogItem;

public class ExtendedWarranty extends ItemDecorator {

    public ExtendedWarranty(CatalogItem item) {
        super(item);
    }

    @Override
    protected String serviceName() {
        return "расширенная гарантия";
    }

    @Override
    protected int servicePrice() {
        return 4900;
    }
}
