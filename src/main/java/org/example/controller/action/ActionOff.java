package org.example.controller.action;

import org.example.model.Garage;

public class ActionOff implements Action {
    private final Garage garage;

    public ActionOff(Garage garage) {
        this.garage = garage;
    }

    @Override
    public void execute() {
        garage.getGate().close();
        garage.getLight().off();
    }
}
