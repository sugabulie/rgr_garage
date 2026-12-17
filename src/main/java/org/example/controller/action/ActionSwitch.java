package org.example.controller.action;

import org.example.model.Garage;

public class ActionSwitch extends Action {

    public ActionSwitch(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.switchActiveDevice();
    }
}