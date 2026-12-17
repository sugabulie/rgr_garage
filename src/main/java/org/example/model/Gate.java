package org.example.model;

public class Gate extends Device {
    private final Light light;

    public Gate(Light light) {
        this.light = light;
    }

    @Override
    public void activate() {
        super.activate();
        if (light != null) {
            light.activate();
        }
    }

    @Override
    public void deactivate() {
        super.deactivate();
        if (light != null) {
            light.deactivate();
        }
    }

    @Override
    public void toggle() {
        super.toggle();
        if (light != null) {
            if (isActive()) {
                light.activate();
            } else {
                light.deactivate();
            }
        }
    }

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