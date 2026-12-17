package org.example.controller;

import lombok.Getter;
import lombok.Setter;
import org.example.controller.action.Action;
import org.example.model.Device;
import org.example.model.Garage;

public class Controller {
    @Getter@Setter
    private Device device;
    @Getter
    private final Garage model;

    public Controller(Garage model) {
        this.model = model;
    }

    public void executeCommand(Action action) {
        action.execute();
    }
}
