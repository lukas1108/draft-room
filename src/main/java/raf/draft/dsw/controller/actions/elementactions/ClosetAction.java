package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class ClosetAction extends AbstractRoomAction {
    public ClosetAction() {
        putValue(SMALL_ICON, loadIcon("/images/closet.png"));
        putValue(NAME, "Closet");
        putValue(SHORT_DESCRIPTION, "Closet");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setCloset();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
