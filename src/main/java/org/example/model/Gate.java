package org.example.model;

/** Ворота гаража. */
public class Gate extends Device {

    @Override
    public String getName() {
        return "Ворота";
    }

    @Override
    protected String getActiveText() {
        return "открыты";
    }

    @Override
    protected String getInactiveText() {
        return "закрыты";
    }
}
