package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class BathAction extends AbstractRoomAction {
    public BathAction() {
        putValue(SMALL_ICON, loadIcon("/images/bath.png"));
        putValue(NAME, "Bath");
        putValue(SHORT_DESCRIPTION, "Bath");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setBath();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
