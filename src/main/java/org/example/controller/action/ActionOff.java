package org.example.controller.action;

import org.example.model.Garage;

public class ActionOff extends Action {

    public ActionOff(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.getActiveDevice().deactivate();
    }
}