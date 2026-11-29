package org.example.controller.action;

import org.example.model.Garage;

public class ActionSwitch implements Action {
    private final Garage garage;

    public ActionSwitch(Garage garage) {
        this.garage = garage;
    }

    @Override
    public void execute() {
        Action action = garage.getGate().isOpen() ? new ActionOff(garage) : new ActionOn(garage);
        action.execute();
    }
}
