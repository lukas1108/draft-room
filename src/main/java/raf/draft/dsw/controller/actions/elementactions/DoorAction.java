package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class DoorAction extends AbstractRoomAction {
    public DoorAction() {
        putValue(SMALL_ICON, loadIcon("/images/door.png"));
        putValue(NAME, "Door");
        putValue(SHORT_DESCRIPTION, "Door");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setDoor();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
