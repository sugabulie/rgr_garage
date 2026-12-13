package org.example.controller.action;

import org.example.model.Garage;

/** Кнопка «swich»: открывает/закрывает ворота. Закрыли — свет гаснет, открыли — свет загорается. */
public class ActionSwitch extends Action {

    public ActionSwitch(Garage garage) {
        super(garage);
    }

    @Override
    public void execute() {
        garage.getGate().toggle();
        if (garage.getGate().isActive()) {
            garage.getLight().activate();
        } else {
            garage.getLight().deactivate();
        }
    }
}
