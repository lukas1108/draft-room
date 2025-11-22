package raf.draft.dsw.controller.actions.elementactions;

import raf.draft.dsw.controller.actions.actionmanager.AbstractRoomAction;
import raf.draft.dsw.controller.statemanager.AddState;

import java.awt.event.ActionEvent;

public class ToiletAction extends AbstractRoomAction {
    public ToiletAction() {
        putValue(SMALL_ICON, loadIcon("/images/toilet.png"));
        putValue(NAME, "Toilet");
        putValue(SHORT_DESCRIPTION, "Toilet");
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        AddState.setToilet();
    }

    @Override
    public boolean accept(Object sender) {
        return super.accept(sender);
    }
}
