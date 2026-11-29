package org.example.controller.action;

import org.example.model.Garage;

public class ActionOn implements Action {
    private final Garage garage;

    public ActionOn(Garage garage) {
        this.garage = garage;
    }

    @Override
    public void execute() {
        garage.getGate().open();
        garage.getLight().on();
    }
}
