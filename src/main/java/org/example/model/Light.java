package org.example.model;

public class Light extends Device {

    @Override
    public String getName() {
        return "Свет";
    }

    @Override
    protected String getActiveText() {
        return "Горит";
    }

    @Override
    protected String getInactiveText() {
        return "Выключен";
    }
}
