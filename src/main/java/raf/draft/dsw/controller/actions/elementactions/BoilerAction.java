package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class BoilerAction extends AbstractRoomAction {
    public BoilerAction() {
        putValue(SMALL_ICON, loadIcon("/images/boiler.png"));
        putValue(NAME, "Boiler");
        putValue(SHORT_DESCRIPTION, "Boiler");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setBoiler();

    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
