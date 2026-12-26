package com.techforge.structural.facade;

import java.util.List;

public class PurchaseResult {

    private final String receipt;
    private final String warrantyCard;
    private final List<String> assemblyReport;

    public PurchaseResult(String receipt, String warrantyCard, List<String> assemblyReport) {
        this.receipt = receipt;
        this.warrantyCard = warrantyCard;
        this.assemblyReport = List.copyOf(assemblyReport);
    }

    public String receipt() {
        return receipt;
    }

    public String warrantyCard() {
        return warrantyCard;
    }

    public List<String> assemblyReport() {
        return assemblyReport;
    }
}
