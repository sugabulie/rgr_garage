package org.example.controller.action;

import org.example.model.Garage;

/** Кнопка «off»: выключает свет. */
public class ActionOff extends Action {

    public ActionOff(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.getLight().deactivate();
    }
}
