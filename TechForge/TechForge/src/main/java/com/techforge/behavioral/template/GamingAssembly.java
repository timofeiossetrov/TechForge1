package com.techforge.behavioral.template;

public class GamingAssembly extends AssemblyProcess {

    @Override
    protected String installSoftware() {
        return "Установка Windows, драйверов видеокарты и Steam";
    }

    @Override
    protected boolean needsStressTest() {
        return true;
    }
}
