package org.example.controller.action;

import org.example.model.Garage;

/** Абстрактная команда: хранит гараж, а конкретное действие определяют наследники. */
public abstract class Action {
    protected final Garage garage;

    protected Action(Garage garage) {
        this.garage = garage;
    }

    public abstract void execute();
}
