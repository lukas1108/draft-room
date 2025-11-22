package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class WashingMachineAction extends AbstractRoomAction {
    public WashingMachineAction() {
        putValue(SMALL_ICON, loadIcon("/images/washing-machine.png"));
        putValue(NAME, "Washing Machine");
        putValue(SHORT_DESCRIPTION, "Washing Machine");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setWashingMachine();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
