package org.example.model;

/** Свет в гараже. */
public class Light extends Device {

    @Override
    public String getName() {
        return "Свет";
    }

    @Override
    protected String getActiveText() {
        return "горит";
    }

    @Override
    protected String getInactiveText() {
        return "выключен";
    }
}
