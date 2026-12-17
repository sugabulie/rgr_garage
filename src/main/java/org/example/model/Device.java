package org.example.model;

import lombok.Getter;

@Getter
public abstract class Device {
    private boolean active;

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public void toggle() {
        if (active) deactivate();
        else activate();
    }

    public abstract String getName();

    protected abstract String getActiveText();

    protected abstract String getInactiveText();

    public String getStatusText() {
        return active ? getActiveText() : getInactiveText();
    }
}
