package org.example.model;

import lombok.Getter;

import java.util.List;

/** Модель: гараж со светом и воротами. */
@Getter
public class Garage {
    private final Light light = new Light();
    private final Gate gate = new Gate();

    /** Свет и ворота как устройства — для единообразной отрисовки. */
    public List<Device> getDevices() {
        return List.of(light, gate);
    }
}
