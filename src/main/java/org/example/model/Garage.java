package org.example.model;

import lombok.Getter;

import java.util.List;

@Getter
public class Garage {
    private final Light light = new Light();
    private final Gate gate = new Gate(light);
    private Device activeDevice = light;

    public void switchActiveDevice() {
        activeDevice = (activeDevice == light) ? gate : light;
    }

    public List<Device> getDevices() {
        return List.of(light, gate);
    }
}