package org.example.controller.action;

import org.example.model.Garage;

public class ActionOn extends Action {

    public ActionOn(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.getActiveDevice().activate();
    }
}