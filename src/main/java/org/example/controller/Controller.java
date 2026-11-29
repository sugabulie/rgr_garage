package org.example.controller;

import lombok.Getter;
import org.example.controller.action.Action;
import org.example.model.Garage;

public class Controller {
    @Getter
    private final Garage model;

    public Controller(Garage model) {
        this.model = model;
    }

    public void executeCommand(Action action) {
        action.execute();
    }
}
