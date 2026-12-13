package org.example.model;

/** Абстракция устройства гаража: общее состояние «включено/выключено» и подписи для индикатора. */
public abstract class Device {
    private boolean active;

    public void activate() {
        active = true;
    }

    public void deactivate() {
        active = false;
    }

    public boolean isActive() {
        return active;
    }

    /** Переключает устройство на противоположное состояние. */
    public void toggle() {
        if (active) deactivate();
        else activate();
    }

    /** Название устройства для индикатора. */
    public abstract String getName();

    /** Подпись, когда устройство активно. */
    protected abstract String getActiveText();

    /** Подпись, когда устройство неактивно. */
    protected abstract String getInactiveText();

    public String getStatusText() {
        return active ? getActiveText() : getInactiveText();
    }
}
