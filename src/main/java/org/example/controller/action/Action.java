package org.example.controller.action;

import org.example.model.Garage;

public abstract class Action {
    protected final Garage garage;

    protected Action(Garage garage) {
        this.garage = garage;
    }

    public abstract void execute();
}
