package org.example.model;

public class Gate extends Device {

    @Override
    public String getName() {
        return "Ворота";
    }

    @Override
    protected String getActiveText() {
        return "Открыты";
    }

    @Override
    protected String getInactiveText() {
        return "Закрыты";
    }
}
