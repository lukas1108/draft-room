package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class BedAction extends AbstractRoomAction {

    public BedAction() {
        putValue(SMALL_ICON, loadIcon("/images/bed.png"));
        putValue(NAME, "Bed");
        putValue(SHORT_DESCRIPTION, "Bed");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setBed();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
