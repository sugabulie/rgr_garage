package org.example.controller.action;

import org.example.model.Garage;

/** Кнопка «on»: включает свет. */
public class ActionOn extends Action {

    public ActionOn(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.getLight().activate();
    }
}
